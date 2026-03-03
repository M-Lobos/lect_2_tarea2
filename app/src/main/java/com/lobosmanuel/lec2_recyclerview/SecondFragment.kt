package com.lobosmanuel.lec2_recyclerview

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.navigation.fragment.findNavController
import com.lobosmanuel.lec2_recyclerview.databinding.FragmentSecondBinding


/**
 * A simple [Fragment] subclass as the second destination in the navigation.
 */
class SecondFragment : Fragment() {

    private var _binding: FragmentSecondBinding? = null

    // This property is only valid between onCreateView and
    // onDestroyView.
    private val binding get() = _binding!!

    private var word: String? = null
    private var position: Int = -1

    // Receiving params from bundle
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            word = it.getString("SelectWord")
            position = it.getInt("position",-1)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentSecondBinding.inflate(inflater, container, false)
        return binding.root
    }


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.textViewSelected.text = word
        binding.editTextWord.setText(word)

        // management to update a word
        binding.btnUpdate.setOnClickListener {
            val newWord = binding.editTextWord.text.toString()
            if (newWord.isNotEmpty()) {
                // Accedemos a la lista global
                MyData.dataList[position] = newWord

                Toast.makeText(requireContext(), "Actualizado", Toast.LENGTH_SHORT).show()
                parentFragmentManager.popBackStack()
            }
        }

        //management to delete a word
        binding.btnDelete.setOnClickListener {
            if (position >= 0 && position < MyData.dataList.size) { // Validación de seguridad
                MyData.dataList.removeAt(position)
                Toast.makeText(requireContext(), "Eliminado", Toast.LENGTH_SHORT).show()
                parentFragmentManager.popBackStack()
            } else {
                Toast.makeText(requireContext(), "Error: Posición inválida", Toast.LENGTH_SHORT).show()
            }
        }

    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
