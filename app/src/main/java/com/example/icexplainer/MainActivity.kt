package com.example.icexplainer

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SearchView
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.icexplainer.data.IcData
import com.example.icexplainer.databinding.ActivityMainBinding
import com.example.icexplainer.models.Ic

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: IcAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()
        setupSearchView()

        adapter.submitList(IcData.getAllIcs())
    }

    private fun setupRecyclerView() {
        adapter = IcAdapter { ic ->
            navigateToDetail(ic)
        }

        binding.recyclerView.apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            adapter = this@MainActivity.adapter
            setHasFixedSize(true)
        }
    }

    private fun setupSearchView() {
        binding.searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {
                return false
            }

            override fun onQueryTextChange(newText: String?): Boolean {
                filterIcs(newText ?: "")
                return true
            }
        })
    }

    private fun filterIcs(query: String) {
        val filteredList = IcData.searchIcs(query)
        adapter.submitList(filteredList)

        if (filteredList.isEmpty()) {
            binding.noResultsText.visibility = View.VISIBLE
            binding.recyclerView.visibility = View.GONE
        } else {
            binding.noResultsText.visibility = View.GONE
            binding.recyclerView.visibility = View.VISIBLE
        }
    }

    private fun navigateToDetail(ic: Ic) {
        val intent = Intent(this, DetailActivity::class.java).apply {
            putExtra("IC_DATA", ic)
        }
        startActivity(intent)
    }
}

