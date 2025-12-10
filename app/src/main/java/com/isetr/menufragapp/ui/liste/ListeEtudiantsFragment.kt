package com.isetr.menufragapp.ui.liste

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.isetr.menufragapp.EtudiantApplication
import com.isetr.menufragapp.data.model.Etudiant
import com.isetr.menufragapp.databinding.FragmentListeEtudiantsBinding
import com.isetr.menufragapp.viewModel.EtudiantViewModel
import com.isetr.menufragapp.viewModel.EtudiantViewModelFactory

class ListeEtudiantsFragment : Fragment() {

    private var _binding: FragmentListeEtudiantsBinding? = null
    private val binding get() = _binding!!
    private lateinit var etudiantAdapter: EtudiantAdapter

    // ViewModel avec Factory pour injection du Repository
    private val etudiantViewModel: EtudiantViewModel by activityViewModels {
        EtudiantViewModelFactory(
            (requireActivity().application as EtudiantApplication).repository
        )
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentListeEtudiantsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Configuration du RecyclerView
        setupRecyclerView()

        // Observation des LiveData
        observeLiveData()
    }

    /**
     * Configure le RecyclerView avec l'adapter
     */
    private fun setupRecyclerView() {
        etudiantAdapter = EtudiantAdapter(
            etudiants = mutableListOf(),
            onItemClicked = { etudiant ->
                Toast.makeText(
                    requireContext(),
                    "Étudiant sélectionné: ${etudiant.nom}",
                    Toast.LENGTH_SHORT
                ).show()
                etudiantViewModel.selectEtudiant(etudiant)
            },
            onDeleteClicked = { etudiant ->
                etudiantViewModel.deleteEtudiant(etudiant)
                Toast.makeText(
                    requireContext(),
                    "Étudiant supprimé: ${etudiant.nom}",
                    Toast.LENGTH_SHORT
                ).show()
            }
        )

        binding.recyclerViewEtudiants.apply {
            layoutManager = LinearLayoutManager(requireContext())
            setHasFixedSize(true)
            adapter = etudiantAdapter
        }
    }

    /**
     * Observe les changements dans le ViewModel
     */
    private fun observeLiveData() {
        // Observation des données (Room met à jour automatiquement via LiveData)
        etudiantViewModel.allEtudiants.observe(viewLifecycleOwner) { etudiants ->
            etudiantAdapter.updateList(etudiants)

            if (etudiants.isNotEmpty()) {
                binding.recyclerViewEtudiants.visibility = View.VISIBLE
                binding.textError.visibility = View.GONE
            } else {
                binding.textError.text = "Aucun étudiant trouvé."
                binding.textError.visibility = View.VISIBLE
                binding.recyclerViewEtudiants.visibility = View.GONE
            }
        }

        // Observation des messages d'erreur
        etudiantViewModel.errorMessage.observe(viewLifecycleOwner) { errorMsg ->
            if (errorMsg != null) {
                binding.textError.text = errorMsg
                binding.textError.visibility = View.VISIBLE
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}