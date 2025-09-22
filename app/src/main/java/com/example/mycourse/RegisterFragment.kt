package com.example.mycourse

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast

class RegisterFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        val view = inflater.inflate(R.layout.fragment_register, container, false)
        
        // Setup click listeners
        setupClickListeners(view)
        
        return view
    }
    
    private fun setupClickListeners(view: View) {
        val btnRegister = view.findViewById<Button>(R.id.btn_register)
        val etUsername = view.findViewById<EditText>(R.id.et_username)
        val etEmail = view.findViewById<EditText>(R.id.et_email)
        val etPhone = view.findViewById<EditText>(R.id.et_phone)
        val etPassword = view.findViewById<EditText>(R.id.et_password)
        val cbTerms = view.findViewById<CheckBox>(R.id.cb_terms)
        val tvLoginLink = view.findViewById<TextView>(R.id.tv_login_link)
        
        btnRegister.setOnClickListener {
            val username = etUsername.text.toString().trim()
            val email = etEmail.text.toString().trim()
            val phone = etPhone.text.toString().trim()
            val password = etPassword.text.toString().trim()
            
            if (username.isNotEmpty() && email.isNotEmpty() && 
                phone.isNotEmpty() && password.isNotEmpty() && cbTerms.isChecked) {
                
                Toast.makeText(context, "Registrasi berhasil! Silakan login.", Toast.LENGTH_SHORT).show()
                
                // Switch to login tab
                (activity as? MainActivity)?.let { mainActivity ->
                    val viewPager = mainActivity.findViewById<androidx.viewpager2.widget.ViewPager2>(R.id.view_pager)
                    viewPager.currentItem = 1 // Switch to login tab
                }
            } else {
                if (!cbTerms.isChecked) {
                    Toast.makeText(context, "Harap setujui syarat dan ketentuan", Toast.LENGTH_SHORT).show()
                } else {
                    Toast.makeText(context, "Silakan isi semua field", Toast.LENGTH_SHORT).show()
                }
            }
        }
        
        tvLoginLink.setOnClickListener {
            // Switch to login tab
            (activity as? MainActivity)?.let { mainActivity ->
                val viewPager = mainActivity.findViewById<androidx.viewpager2.widget.ViewPager2>(R.id.view_pager)
                viewPager.currentItem = 1 // Switch to login tab
            }
        }
    }
}