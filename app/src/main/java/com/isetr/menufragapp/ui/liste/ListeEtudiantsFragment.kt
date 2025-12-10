package com.isetr.menufragapp.ui.liste

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.Observer
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.isetr.menufragapp.R
import com.isetr.menufragapp.data.Etudiant
import com.isetr.menufragapp.databinding.FragmentListeEtudiantsBinding
import com.isetr.menufragapp.viewModel.EtudiantViewModel

class ListeEtudiantsFragment : Fragment() {

    private var _binding: FragmentListeEtudiantsBinding? = null
    private val binding get() = _binding!!
    private lateinit var etudiantAdapter: EtudiantAdapter
    private val etudiantViewModel: EtudiantViewModel by activityViewModels()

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
        fillRecyclerView()

        // Observation des LiveData
        observeLiveData()
    }

    /**
     * Configure le RecyclerView avec l'adapter
     */
    private fun fillRecyclerView() {
        val recyclerView: RecyclerView = binding.recyclerViewEtudiants
        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        recyclerView.setHasFixedSize(true)

        etudiantAdapter = EtudiantAdapter(
            etudiants = mutableListOf(),
            onItemClicked = { etudiant ->
                Toast.makeText(
                    requireContext(),
                    "Étudiant sélectionné ${etudiant.email}",
                    Toast.LENGTH_SHORT
                ).show()

                // Mettre à jour le LiveData dans le ViewModel
                etudiantViewModel.selectionnerEtudiant(etudiant)

                // Navigation vers le fragment de détails (à compléter)
                // findNavController().navigate(R.id.action_nav_liste_etudiants_to_nav_detail_etudiant)
            }
        )
        recyclerView.adapter = etudiantAdapter
    }

    /**
     * Observe les changements dans le ViewModel
     */
    private fun observeLiveData() {
        // Observation des données (RecyclerView)
        etudiantViewModel.etudiants.observe(viewLifecycleOwner, Observer { etudiants ->
            etudiantAdapter.updateList(etudiants)

            // Si on a des données, on affiche la liste et on masque le texte d'erreur
            if (etudiants.isNotEmpty()) {
                binding.recyclerViewEtudiants.visibility = View.VISIBLE
                binding.textError.visibility = View.GONE
            } else if (etudiantViewModel.errorMessage.value == null) {
                // Si la liste est vide, afficher le message "Aucun étudiant trouvé"
                binding.textError.text = "Aucun étudiant trouvé."
                binding.textError.visibility = View.VISIBLE
                binding.recyclerViewEtudiants.visibility = View.GONE
            }
        })

        // Observation des messages d'erreur
        etudiantViewModel.errorMessage.observe(viewLifecycleOwner, Observer { errorMsg ->
            if (errorMsg != null) {
                binding.textError.text = errorMsg
                binding.textError.visibility = View.VISIBLE
                binding.recyclerViewEtudiants.visibility = View.GONE
            } else {
                // Masquer le texte d'erreur si l'erreur a été effacée
                binding.textError.visibility = View.GONE
            }
        })
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}