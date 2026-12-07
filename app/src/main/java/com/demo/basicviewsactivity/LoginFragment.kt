package com.demo.basicviewsactivity

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.inputmethod.EditorInfo
import androidx.core.widget.doAfterTextChanged
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.demo.basicviewsactivity.databinding.FragmentLoginBinding
import com.google.android.material.textfield.TextInputLayout

/**
 * A demo sign-in screen. Any well-formed email address and a password with at least
 * [LoginFormValidator.MIN_PASSWORD_LENGTH] characters continue to the first fragment.
 */
class LoginFragment : Fragment() {

    private var _binding: FragmentLoginBinding? = null

    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        _binding = FragmentLoginBinding.inflate(inflater, container, false)
        return binding.root

    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.emailEdit.doAfterTextChanged { binding.emailInput.error = null }
        binding.passwordEdit.doAfterTextChanged { binding.passwordInput.error = null }

        binding.signInButton.setOnClickListener { signIn() }
        binding.passwordEdit.setOnEditorActionListener { _, actionId, _ ->
            if (actionId == EditorInfo.IME_ACTION_DONE) {
                signIn()
                true
            } else {
                false
            }
        }
    }

    private fun signIn() {
        val email = binding.emailEdit.text?.toString().orEmpty()
        val password = binding.passwordEdit.text?.toString().orEmpty()

        when (LoginFormValidator.validate(email, password)) {
            LoginFormError.INVALID_EMAIL -> showError(
                binding.emailInput, R.string.login_error_email
            )
            LoginFormError.PASSWORD_TOO_SHORT -> showError(
                binding.passwordInput, R.string.login_error_password
            )
            null -> findNavController().navigate(R.id.action_LoginFragment_to_FirstFragment)
        }
    }

    private fun showError(input: TextInputLayout, message: Int) {
        input.error = getString(message)
        input.requestFocus()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
