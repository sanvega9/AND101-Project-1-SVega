package com.driuft.hellosquirrel

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.content.res.AppCompatResources
import androidx.core.net.toUri
import android.widget.ProgressBar


class MainActivity : AppCompatActivity() {

    private lateinit var profileImage: ImageView
    private lateinit var profileName: TextView
    private lateinit var profileBio: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        configureViews()
        setupProfile()
    }

    private fun configureViews() {
        profileImage = findViewById(R.id.profile_image)
        profileName = findViewById(R.id.profile_name)
        profileBio = findViewById(R.id.profile_bio)

        findViewById<ImageView>(R.id.github_icon).setOnClickListener {
            openGitHubProfile()
        }
    }

    private fun openGitHubProfile() {
        val githubUrl = getString(R.string.github_url)
        startActivity(Intent(Intent.ACTION_VIEW, githubUrl.toUri()))
    }

    private fun setupProfile() {
        configureImage()
        configureName()
        configureSkills()
    }

    private fun configureImage() {
        profileImage.setImageDrawable(AppCompatResources.getDrawable(this, R.drawable.ic_launcher_foreground))
    }

    private fun configureName() {
        val fullName = getString(R.string.full_name, getString(R.string.first_name), getString(R.string.last_name))
        profileName.text = fullName
    }
    private fun configureSkills(){
        animateSkillProgress(R.id.skill_java_progress,80)
        animateSkillProgress(R.id.skill_python_progress, 90)
        animateSkillProgress(R.id.skill_html_progress, 93)

    }
    private fun animateSkillProgress(progressBarId: Int, targetProgress: Int) {
        val progressBar = findViewById<ProgressBar>(progressBarId)
        Thread {
            for (i in 0..targetProgress) {
                Thread.sleep(10)
                runOnUiThread {
                    progressBar.progress = i
                }
            }
        }.start()
    }

}

