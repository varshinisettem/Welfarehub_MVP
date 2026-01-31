package com.example.welfareassist.logic

import com.example.welfareassist.model.User
import com.example.welfareassist.model.Scheme

object EligibilityLogic {

    fun checkEligibility(user: User, scheme: Scheme): Pair<Boolean, String> {
        if (user.age < scheme.minAge || user.age > scheme.maxAge) {
            return Pair(false, "Age not in eligible range")
        }
        if (user.income > scheme.incomeLimit) {
            return Pair(false, "Income exceeds limit")
        }
        if (user.state != scheme.state) {
            return Pair(false, "Scheme not available in your state")
        }
        return Pair(true, "Eligible")
    }
}