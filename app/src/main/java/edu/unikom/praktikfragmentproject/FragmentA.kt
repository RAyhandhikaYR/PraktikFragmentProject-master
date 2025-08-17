package edu.unikom.praktikfragmentproject

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import edu.unikom.myapplication.R

class FragmentA : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_a, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val btnSubmit = view.findViewById<Button>(R.id.btnSubmit)
        val btnFragmentB = view.findViewById<Button>(R.id.btnToFragmenB)
        val txtValue = view.findViewById<TextView>(R.id.txtValue)

        val fragmentManager = parentFragmentManager

        val dataFromFragmentB = arguments?.getString("DATA_KEY")
        txtValue.text = dataFromFragmentB

        btnSubmit.setOnClickListener {
            Toast.makeText(requireContext(), "Submit di Halaman ini", Toast.LENGTH_SHORT).show()
        }

        btnFragmentB.setOnClickListener {
            val fragmentB = FragmentB()
            fragmentManager.beginTransaction()
                .replace(R.id.frameContainer, fragmentB, fragmentB::class.java.simpleName)
                .addToBackStack(null)
                .commit()
        }
    }


}