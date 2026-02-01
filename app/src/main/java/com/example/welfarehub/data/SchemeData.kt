package com.example.welfareassist.data

import com.example.welfareassist.model.Scheme

object SchemeData {
    val schemes = listOf(
        Scheme(
            name = "Cattle Subsidy",
            minAge = 18,
            maxAge = 60,
            incomeLimit = 250000,
            state = "AP",
            description = "Government help for buying cows or buffaloes"
        ),
        Scheme(
            name = "Post Matric Scholarship",
            minAge = 17,
            maxAge = 25,
            incomeLimit = 250000,
            state = "AP",
            description = "Financial support for higher education"
        ),
        Scheme(
            name = "Unemployment Allowance",
            minAge = 21,
            maxAge = 35,
            incomeLimit = 200000,
            state = "AP",
            description = "Monthly allowance for unemployed youth"
        ),
        Scheme(
            name = "pension",
            minAge = 60,
            maxAge = 100,
            incomeLimit = 200000,
            state = "AP",
            description = "NTR bharosa pension sceheme"
        )
    )
}