package com.example.a126lttd02_act88_2415053122305

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.a126lttd02_act88_2415053122305.Adapter.VatTuAdapter
import com.example.a126lttd02_act88_2415053122305.databinding.ActivityMainBinding
import com.example.a126lttd02_act88_2415053122305.models.VatTu

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private val dsVatTu = mutableListOf<VatTu>()
    private lateinit var adapter: VatTuAdapter
    override fun onCreate(savedInstanceState: Bundle?) {
        binding = ActivityMainBinding.inflate(layoutInflater)
        super.onCreate(savedInstanceState)
        setContentView(binding.root)
        binding.btnThem.setOnClickListener {
            themVatTu_2305()
        }

    }
    fun themVatTu_2305(){
        val tenVatTu_2305 = binding.edtTenVatTu.text.toString()
        val tonDau_2305 = binding.edtTonDau.text.toString().toIntOrNull()
    }
}