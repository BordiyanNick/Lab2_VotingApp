package com.example.lab2_votingapp.model

import java.util.UUID

data class VoteOption(
    val id: String = UUID.randomUUID().toString(),
    val name: String,
    val votes: Int = 0
)
