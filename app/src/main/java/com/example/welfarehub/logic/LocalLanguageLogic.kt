package com.example.welfareassist.logic

fun detectScheme(query: String): String? {
    val q = query.lowercase()

    return when {
        q.contains("cow") || q.contains("buffalo") || q.contains("pashu") ->
            "Cattle Subsidy"

        q.contains("college") || q.contains("scholarship") ->
            "Post Matric Scholarship"

        q.contains("job") || q.contains("unemployed") ->
            "Unemployment Allowance"

        else -> null
    }
}