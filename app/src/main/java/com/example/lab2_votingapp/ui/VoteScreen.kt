package com.example.lab2_votingapp.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.lab2_votingapp.viewmodel.VoteViewModel

@Composable
fun VoteScreen(viewModel: VoteViewModel = viewModel()) {
    val options by viewModel.sortedOptions.collectAsState()
    val leader by viewModel.leader.collectAsState()

    var newOptionText by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF9F9FB))
            .padding(16.dp)
    ) {
        Text(
            text = "🏆 Голосування",
            fontSize = 32.sp,
            fontWeight = FontWeight.ExtraBold,
            color = Color.DarkGray,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        if (leader != null) {
            val leaderText = buildAnnotatedString {
                withStyle(style = SpanStyle(color = Color.DarkGray)) {
                    append("Лідер: ")
                }
                withStyle(style = SpanStyle(color = Color(0xFF5C54D3), fontWeight = FontWeight.Bold)) {
                    append("${leader!!.name} ")
                }
                withStyle(style = SpanStyle(color = Color.DarkGray)) {
                    append("(${leader!!.votes} голосів)")
                }
            }
            Text(
                text = leaderText,
                fontSize = 18.sp,
                modifier = Modifier.padding(bottom = 16.dp)
            )
        } else {
            Text(
                text = "Голосування ще не розпочато",
                fontSize = 18.sp,
                color = Color.DarkGray,
                modifier = Modifier.padding(bottom = 16.dp)
            )
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedTextField(
                value = newOptionText,
                onValueChange = { newOptionText = it },
                placeholder = {
                    Text(
                        "Додати варіант...",
                        color = Color.LightGray,
                        fontSize = 16.sp
                    )
                },
                modifier = Modifier
                    .weight(1f)
                    .padding(end = 8.dp)
                    .height(56.dp),
                shape = RoundedCornerShape(16.dp),
                singleLine = true,
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color(0xFFF0F0F2),
                    unfocusedContainerColor = Color(0xFFF0F0F2),
                    focusedIndicatorColor = Color.LightGray,
                    unfocusedIndicatorColor = Color.Transparent
                )
            )

            Button(
                onClick = {
                    viewModel.addOption(newOptionText)
                    newOptionText = ""
                },
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF5C54D3)),
                modifier = Modifier.height(56.dp)
            ) {
                Text(
                    text = "+ Додати",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(bottom = 16.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            items(
                items = options,
                key = { it.id }
            ) { option ->
                VoteCard(
                    option = option,
                    onVoteClick = { viewModel.vote(it) },
                    isLeader = leader?.id == option.id
                )
            }
        }
    }
}
