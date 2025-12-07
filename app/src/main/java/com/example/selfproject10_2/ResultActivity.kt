package com.example.selfproject10_2

import android.graphics.Color
import android.graphics.Typeface
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.RatingBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ResultActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.result)
        title = "투표결과"

        val intent = intent
        val voteResult = intent.getIntArrayExtra("VoteCount")
        val imageName = intent.getStringArrayExtra("ImageName")

        if (voteResult == null || imageName == null) {
            finish()
            return
        }

        val tv = arrayOfNulls<TextView>(imageName.size)
        val rbar = arrayOfNulls<RatingBar>(imageName.size)

        val tvID = arrayOf(
            R.id.tv1, R.id.tv2, R.id.tv3,
            R.id.tv4, R.id.tv5, R.id.tv6,
            R.id.tv7, R.id.tv8, R.id.tv9
        )
        val rbarID = arrayOf(
            R.id.rabr1, R.id.rabr2, R.id.rabr3,
            R.id.rabr4, R.id.rabr5, R.id.rabr6,
            R.id.rabr7, R.id.rabr8, R.id.rabr9
        )

        for (i in voteResult!!.indices) {
            tv[i] = findViewById(tvID[i])
            rbar[i] = findViewById(rbarID[i])
        }

        for (i in voteResult.indices) {
            tv[i]!!.setText(imageName[i])
            rbar[i]!!.setRating(voteResult[i].toFloat())
        }

        val btnReturn = findViewById<Button>(R.id.btnReturn)
        btnReturn.setOnClickListener {
            finish()
        }
        val imageField = arrayOf(
            R.drawable.pic1, R.drawable.pic2, R.drawable.pic3,
            R.drawable.pic4, R.drawable.pic5, R.drawable.pic6,
            R.drawable.pic7, R.drawable.pic8, R.drawable.pic9
        )
        var maxIndex = 0
        for (i in voteResult.indices) {
            if (voteResult[i] > voteResult[maxIndex]) {
                maxIndex = i
            }
        }
        val tvTop = findViewById<TextView>(R.id.textView10)
        val ivTop = findViewById<ImageView>(R.id.imageView4)

        tvTop.apply {
            text = imageName[maxIndex]
            setTextColor(Color.BLUE)
            setTypeface(null, Typeface.BOLD)
        }
        ivTop.setImageResource(imageField[maxIndex])
    }
}