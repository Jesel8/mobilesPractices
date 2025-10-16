package com.example.projectcourse.presentation.ui

object NavRoutes {
    const val DASHBOARD = "dashboard"
    const val DETAILS = "details"
    const val ADD = "add"
    const val EDIT = "edit"

    fun details (id : String) = "$DETAILS/$id"
    fun edit (id: String) = "$EDIT/$id"
}