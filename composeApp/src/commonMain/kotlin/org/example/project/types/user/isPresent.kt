package org.example.project.types.user

fun User.isPresent(): Boolean {
    return this != getEmptyUserValue()
}