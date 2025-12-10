package com.isetr.menufragapp.ui.ajout

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.Observer
import com.isetr.menufragapp.data.Etudiant
import com.isetr.menufragapp.databinding.FragmentAjoutEtudiantBinding
import com.isetr.menufragapp.viewModel.EtudiantViewModel

class AjoutEtudiantFragment : Fragment() {

    private var _binding: FragmentAjoutEtudiantBinding? = null
    private val etudiantViewModel: EtudiantViewModel by activityViewModels()
    private val binding get() = _binding!!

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

        // Observer le résultat de l'ajout
        observeAddResult()
    }

    /**
     * Observe le résultat de l'ajout d'étudiant
     */
    private fun observeAddResult() {
        etudiantViewModel.addResult.observe(viewLifecycleOwner, Observer { etudiant ->
            if (etudiant != null) {
                Toast.makeText(
                    requireContext(),
                    "Étudiant ajouté avec succès : ${etudiant.identifiant}",
                    Toast.LENGTH_SHORT
                ).show()

                // Vider les champs
                clearFields()
            }
        })

        // Observer les erreurs
        etudiantViewModel.errorMessage.observe(viewLifecycleOwner, Observer { error ->
            if (error != null) {
                Toast.makeText(requireContext(), error, Toast.LENGTH_LONG).show()
            }
        })
    }

    private fun ajouterEtudiant() {
        val id = binding.editTextId.text.toString()
        val filiere = binding.editTextClasse.text.toString()
        val email = binding.editTextMail.text.toString()

        if (id.isNotBlank() && filiere.isNotBlank() && email.isNotBlank()) {
            val nouvelEtudiant = Etudiant(
                identifiant = id,
                classe = filiere,
                email = email
            )

            // Appel de l'API via le ViewModel
            etudiantViewModel.addNewEtudiant(nouvelEtudiant)

        } else {
            Toast.makeText(
                requireContext(),
                "Veuillez remplir tous les champs obligatoires",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    private fun clearFields() {
        binding.editTextClasse.text?.clear()
        binding.editTextMail.text?.clear()
        binding.editTextId.text?.clear()
        binding.inputLayoutId.error = null
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}