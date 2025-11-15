package com.example.icexplainer

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.icexplainer.databinding.ActivityDetailBinding
import com.example.icexplainer.models.Ic

class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding
    private lateinit var ic: Ic

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        @Suppress("DEPRECATION")
        ic = intent.getParcelableExtra<Ic>("IC_DATA") ?: run {
            finish()
            return
        }

        setupToolbar()
        displayIcDetails()
        setupShareButton()
    }

    private fun setupToolbar() {
        setSupportActionBar(binding.toolbar)
        supportActionBar?.apply {
            setDisplayHomeAsUpEnabled(true)
            title = ic.name
        }
        binding.toolbar.setNavigationOnClickListener {
            finish()
        }
    }

    private fun displayIcDetails() {
        binding.apply {
            ivPinDiagramLarge.setImageResource(ic.pinDrawableRes)
            tvIcName.text = ic.name
            tvCategory.text = getString(R.string.category_label, ic.category)
            tvFullDescription.text = ic.fullDescription

            tvFeatures.text = ic.features.joinToString("\n") { "• $it" }
            tvApplications.text = ic.applications.joinToString("\n") { "• $it" }

            tvSpecifications.text = ic.specifications.entries.joinToString("\n") { (key, value) ->
                "$key: $value"
            }
        }
    }

    private fun setupShareButton() {
        binding.fabShare.setOnClickListener {
            shareIcInfo()
        }
    }

    private fun shareIcInfo() {
        val shareText = buildString {
            append("📟 ${ic.name}\n")
            append("Category: ${ic.category}\n\n")
            append("📝 Description:\n${ic.fullDescription}\n\n")
            append("✨ Features:\n")
            ic.features.forEach { append("• $it\n") }
            append("\n🔧 Applications:\n")
            ic.applications.forEach { append("• $it\n") }
            append("\n📊 Specifications:\n")
            ic.specifications.forEach { (key, value) ->
                append("$key: $value\n")
            }
            append("\nShared from IC Reference App")
        }

        val sendIntent = Intent().apply {
            action = Intent.ACTION_SEND
            putExtra(Intent.EXTRA_TEXT, shareText)
            type = "text/plain"
        }

        startActivity(Intent.createChooser(sendIntent, getString(R.string.share_via)))
    }
}

