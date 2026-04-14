package com.example.paateresia

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.AdView
import com.google.android.gms.ads.LoadAdError
import com.google.android.gms.ads.MobileAds
import com.google.android.gms.ads.interstitial.InterstitialAd
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback

class MainActivity : AppCompatActivity() {

   var mInterstitialAd: InterstitialAd?=null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

//        initialize the ad
        MobileAds.initialize(applicationContext)

        val adview=findViewById<AdView>(R.id.adview)

        val adrequest= AdRequest.Builder().build()
        adview.loadAd(adrequest)
        loadInterstitial()


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val healthy_recipes=findViewById<Button>(R.id.healthy_recipes)
        healthy_recipes.setOnClickListener {
            val intent= Intent(applicationContext, Healthyrecipes::class.java)
            startActivity(intent)
            showInterstitialAd()

        }
        val nutrition=findViewById<Button>(R.id.nutrition_advice)
        nutrition.setOnClickListener {
            val intent= Intent(this, Nutrition::class.java)
            startActivity(intent)

        }
        val meditation=findViewById<Button>(R.id.meditation)
        meditation.setOnClickListener {
            val intent= Intent(this, Meditation::class.java)
            startActivity(intent)
        }
        val hydration_alert=findViewById<Button>(R.id.hydration_alert)
        hydration_alert.setOnClickListener {
            val intent= Intent(this, Hydrationalert::class.java)
            startActivity(intent)
        }
        val start_exercise=findViewById<Button>(R.id.start_exercise)
        start_exercise.setOnClickListener {
            val intent= Intent(this,Startexercise::class.java)
            startActivity(intent)
        }
        val daily_motivation=findViewById<Button>(R.id.daily_motivation)
        daily_motivation.setOnClickListener {
            val intent= Intent(this, Dailymotivation::class.java)
            startActivity(intent)
        }
        val weekly_goals=findViewById<Button>(R.id.weekly_goals)
        weekly_goals.setOnClickListener {
            val intent= Intent(this, Weeklygoals::class.java)
            startActivity(intent)
        }
        val check_progress=findViewById<Button>(R.id.check_progress)
        check_progress.setOnClickListener {
            val intent= Intent(this, Checkprogress::class.java)
            startActivity(intent)
        }
    }
//    create a loadad function
fun loadInterstitial(){
//    request the ad
    val adrequest= AdRequest.Builder().build()

    InterstitialAd.load(this,
        "ca-app-pub-3940256099942544/1033173712",
        adrequest,
        object : InterstitialAdLoadCallback(){
            override fun onAdLoaded(ad: InterstitialAd) {
                mInterstitialAd=ad
            }

            override fun onAdFailedToLoad(p0: LoadAdError) {
                mInterstitialAd=null
            }
        }
        )
}

//    create the show ad function
fun showInterstitialAd(){
    if (mInterstitialAd!=null){
        mInterstitialAd?.show(this)
    }
}


}