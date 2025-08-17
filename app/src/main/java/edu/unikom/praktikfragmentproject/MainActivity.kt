package edu.unikom.praktikfragmentproject

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import edu.unikom.myapplication.R
import edu.unikom.myapplication.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

// Nama : Rayhandhika Yusuf R
// Kelas : IF - 13K
// NIM : 10122905

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

       binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val fragmentManager = supportFragmentManager
        val fragmentA = FragmentA()
        val fragmentB = FragmentB()

        fragmentManager.beginTransaction()
            .add(R.id.frameContainer, fragmentA, fragmentA::class.java.simpleName)
            .commit()

        binding.btnA.setOnClickListener {
            var fragment = fragmentManager.findFragmentByTag(FragmentA::class.java.simpleName)

            if(fragment !is FragmentA) {
                fragmentManager.beginTransaction()
                    .replace(R.id.frameContainer, fragmentA, fragmentA::class.java.simpleName)
                    .commit()
            }
        }

        binding.btnB.setOnClickListener {
            var fragment = fragmentManager.findFragmentByTag(FragmentB::class.java.simpleName)

            if(fragment !is FragmentB) {
                fragmentManager.beginTransaction()
                    .replace(R.id.frameContainer, fragmentB, fragmentB::class.java.simpleName)
                    .commit()
            }
        }


    }
}