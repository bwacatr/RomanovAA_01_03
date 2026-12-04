package com.bignerdranch.android.romanovaa_01_03

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.ImageButton
import android.widget.Spinner
import androidx.fragment.app.FragmentManager
import androidx.fragment.app.FragmentTransaction

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

/**
 * A simple [Fragment] subclass.
 * Use the [CalculatorFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class CalculatorFragment : Fragment() {
    // TODO: Rename and change types of parameters
    private var param1: String? = null
    private var param2: String? = null

    lateinit var calcButton: Button
    lateinit var backButton: ImageButton

    lateinit var spinner : Spinner

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            param1 = it.getString(ARG_PARAM1)
            param2 = it.getString(ARG_PARAM2)
        }
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        spinner = view.findViewById(R.id.spinnerCalc) // заполняет спиннер с помощью массива строк spinnerArray

        ArrayAdapter.createFromResource(
            requireContext(),
            R.array.spinnerArray,
            android.R.layout.simple_spinner_item
        ).also { adapter ->
            adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
            spinner.adapter = adapter
        }

        calcButton = view.findViewById(R.id.calcButton)

        calcButton.setOnClickListener{
            calculate(view)
        }

        backButton = view.findViewById(R.id.backButton)

        backButton.setOnClickListener{ //возвращает на страницу регистрации
            val fragmentManager: FragmentManager = parentFragmentManager
            val fragmentTransaction: FragmentTransaction = fragmentManager.beginTransaction()


            fragmentTransaction.replace(R.id.fragmentContainer, LoginFragment())
            fragmentTransaction.addToBackStack(LoginFragment.toString())
            fragmentTransaction.commit()
        }
    }

    fun calculate(view: View) // в зависимости от выбранного типа квартиры использует разные формулы для вычисления цены квартиры, а после переходит на следующую страницу
    {
        val enterMeters :EditText = view.findViewById(R.id.enterMetres)

        var pricePerMeter = 150000

        var resultPrice = 0.0

        if  (spinner.selectedItem != null) {

            if (spinner.selectedItem == "1-о комнатная квартира") {
                resultPrice = pricePerMeter * enterMeters.text.toString().toDouble() * 1.4
            } else if (spinner.selectedItem == "2-х комнатная квартира") {
                resultPrice = pricePerMeter * enterMeters.text.toString().toDouble()
            } else if (spinner.selectedItem == "3-х комнатная квартира") {
                resultPrice = pricePerMeter * enterMeters.text.toString().toDouble() * 0.8
            } else if (spinner.selectedItem == "Студия") {
                resultPrice = pricePerMeter * enterMeters.text.toString().toDouble() * 1.1
            }


            var fragment : ResultFragment = ResultFragment()

            var args : Bundle = Bundle()
            args.putString("result", resultPrice.toString())
            args.putString("meters", enterMeters.text.toString())

            fragment.arguments = args

            val fragmentManager: FragmentManager = parentFragmentManager
            val fragmentTransaction: FragmentTransaction = fragmentManager.beginTransaction()


            fragmentTransaction.replace(R.id.fragmentContainer, fragment)
            fragmentTransaction.addToBackStack(CalculatorFragment.toString())
            fragmentTransaction.commit()
        }


    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_calculator, container, false)
    }

    companion object {
        /**
         * Use this factory method to create a new instance of
         * this fragment using the provided parameters.
         *
         * @param param1 Parameter 1.
         * @param param2 Parameter 2.
         * @return A new instance of fragment CalculatorFragment.
         */
        // TODO: Rename and change types and number of parameters
        @JvmStatic
        fun newInstance(param1: String, param2: String) =
            CalculatorFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_PARAM1, param1)
                    putString(ARG_PARAM2, param2)
                }
            }
    }
}