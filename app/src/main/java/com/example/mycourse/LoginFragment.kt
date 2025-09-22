package com.example.mycourse

import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast

class LoginFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        val view = inflater.inflate(R.layout.fragment_login, container, false)
        
        // Setup click listeners
        setupClickListeners(view)
        
        return view
    }
    
    private fun setupClickListeners(view: View) {
        val btnLogin = view.findViewById<Button>(R.id.btn_login)
        val etUsername = view.findViewById<EditText>(R.id.et_username)
        val etPassword = view.findViewById<EditText>(R.id.et_password)
        val tvRegisterLink = view.findViewById<TextView>(R.id.tv_register_link)
        
        btnLogin.setOnClickListener {
            val username = etUsername.text.toString().trim()
            val password = etPassword.text.toString().trim()
            
            if (username.isNotEmpty() && password.isNotEmpty()) {
                // Simple validation - in real app, this would be proper authentication
                Toast.makeText(context, "Login berhasil!", Toast.LENGTH_SHORT).show()
                
                // Navigate to HomeActivity
                val intent = Intent(context, HomeActivity::class.java)
                startActivity(intent)
            } else {
                Toast.makeText(context, "Silakan isi semua field", Toast.LENGTH_SHORT).show()
            }
        }
        
        tvRegisterLink.setOnClickListener {
            // Switch to register tab
            (activity as? MainActivity)?.let { mainActivity ->
                val viewPager = mainActivity.findViewById<androidx.viewpager2.widget.ViewPager2>(R.id.view_pager)
                viewPager.currentItem = 0 // Switch to register tab
            }
        }
    }
}