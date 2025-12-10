package com.isetr.menufragapp.ui.ajout

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import com.isetr.menufragapp.EtudiantApplication
import com.isetr.menufragapp.R
import com.isetr.menufragapp.data.model.Etudiant
import com.isetr.menufragapp.databinding.FragmentAjoutEtudiantBinding
import com.isetr.menufragapp.viewModel.EtudiantViewModel
import com.isetr.menufragapp.viewModel.EtudiantViewModelFactory

class AjoutEtudiantFragment : Fragment() {

    private var _binding: FragmentAjoutEtudiantBinding? = null
    private val binding get() = _binding!!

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
        _binding = FragmentAjoutEtudiantBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.boutonAjouter.setOnClickListener {
            ajouterEtudiant()
        }

        // Observer les erreurs
        observeErrors()
    }

    /**
     * Observe les messages d'erreur du ViewModel
     */
    private fun observeErrors() {
        etudiantViewModel.errorMessage.observe(viewLifecycleOwner) { error ->
            if (error != null) {
                Toast.makeText(requireContext(), error, Toast.LENGTH_LONG).show()
            }
        }
    }

    /**
     * Ajoute un nouvel étudiant dans la base de données Room
     */
    private fun ajouterEtudiant() {
        val nom = binding.editTextId.text.toString().trim()
        val mail = binding.editTextMail.text.toString().trim()
        val classe = binding.editTextClasse.text.toString().trim()

        // Validation des champs
        if (nom.isBlank() || mail.isBlank() || classe.isBlank()) {
            Toast.makeText(
                requireContext(),
                "Veuillez remplir tous les champs",
                Toast.LENGTH_SHORT
            ).show()
            return
        }

        // Création de l'étudiant (id = 0 pour auto-génération)
        val nouvelEtudiant = Etudiant(
            id = 0,
            nom = nom,
            mail = mail,
            classe = classe
        )

        // Ajout via le ViewModel
        etudiantViewModel.addEtudiant(nouvelEtudiant)

        Toast.makeText(
            requireContext(),
            "Étudiant $nom ajouté avec succès!",
            Toast.LENGTH_SHORT
        ).show()

        // Vider les champs
        clearFields()

        // Optionnel: Navigation vers la liste
        // findNavController().navigate(R.id.action_ajout_to_liste)
    }

    private fun clearFields() {
        binding.editTextId.text?.clear()
        binding.editTextMail.text?.clear()
        binding.editTextClasse.text?.clear()
        binding.inputLayoutId.error = null
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}