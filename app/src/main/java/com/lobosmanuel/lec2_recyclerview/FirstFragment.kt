package com.lobosmanuel.lec2_recyclerview

import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.lobosmanuel.lec2_recyclerview.databinding.FragmentFirstBinding

/**
 * A simple [Fragment] subclass as the default destination in the navigation.
 */
class FirstFragment : Fragment() {

    // 1. Create a list that holds/represent data
    private val dataList = MyData.dataList//changed to update and delete
    private var _binding: FragmentFirstBinding? = null

    // This property is only valid between onCreateView and
    // onDestroyView.
    private val binding get() = _binding!!  //Es una medida de seguridad para evitar los memory leaks

    // 2. Declare the adapter on a global scope; lateinit gives a flexibility to init the variable later in the program
    private lateinit var adapter: WordAdapter // this class will be created later

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        _binding = FragmentFirstBinding.inflate(inflater, container, false)
        return binding.root

    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        //CHARGING DATA
        //A. instancing the adapter and passing the data with the words
        //setData()

        //B. Initializing adapter of the clase
        adapter = WordAdapter (dataList as MutableList<String?> as MutableList<String>){
            //crate destiny fragment
            selectWord, position -> val secondFragment = SecondFragment()

            //crate bundle and passing word and position
                //instance of bundle from Bunble()
            val bundle = Bundle()
                //catching the selected word by value and position
            bundle.putString("SelectWord", selectWord)
            bundle.putInt("position", position)
            secondFragment.arguments = bundle

            //transaction from first to second fragment
            parentFragmentManager.beginTransaction()
                .replace(R.id.nav_host_fragment_content_main, secondFragment)
                .addToBackStack(  null)
                .commit()
        }

        //testing words
        Log.d("Listado", setData().toString())

        //C. passing the adapter to the recyclerView
        binding.Rv.setAdapter(adapter)

        //D. Instructing the RV how to show the data
        binding.Rv.setLayoutManager(LinearLayoutManager(getContext()))
        binding.Rv.setHasFixedSize(true)

        //Setting the FAB to add new words
        binding!!.fab.setOnClickListener{
            addNewWord()
        }
    }

    //3 define the functions that are used inside the class
    private fun setData(): MutableList<String> {
        // calls the list only if it is empty to avoid duplicates
        if (dataList.isEmpty()) {
            for (i in 0..98) {
                dataList.add("Palabra $i")
            }
        }
        return dataList
    }

    //crating words through fav button
    private fun addNewWord(){
        val newIndex = dataList.size
        val newWord = "Palabra $newIndex"

        dataList.add(newWord)
        adapter.notifyItemInserted(newIndex)
        binding!!.Rv.scrollToPosition(newIndex)
            }


    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    override fun onResume() {
        super.onResume()

        if (::adapter.isInitialized) {
            adapter.notifyDataSetChanged()
        }
    }
}

