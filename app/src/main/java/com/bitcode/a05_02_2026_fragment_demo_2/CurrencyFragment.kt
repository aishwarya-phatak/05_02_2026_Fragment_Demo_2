package com.bitcode.a05_02_2026_fragment_demo_2

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.bitcode.a05_02_2026_fragment_demo_2.databinding.CounterFragmentBinding

class CurrencyFragment : Fragment() {

    private lateinit var counterFragmentBinding: CounterFragmentBinding

    var title: String = ""
        set(value) {
            field = value
            counterFragmentBinding.txtViewTitle.text = field
        }

    var count: Int = 0
        set(value) {
            field = value
            counterFragmentBinding.txtViewCount.text = "$field"
        }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        counterFragmentBinding = CounterFragmentBinding.inflate(inflater)
        counterFragmentBinding.txtViewTitle.text = "Counter Fragment"
        initListeners()
        return counterFragmentBinding.root
    }

    fun initListeners() {
        counterFragmentBinding.btnAdd.setOnClickListener {
            ++count
        }

        counterFragmentBinding.btnSubtract.setOnClickListener {
            if (count > 0) {
                --count
            }
        }
    }
}