package com.example.frontend_hospital.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.frontend_hospital.R
import com.example.frontend_hospital.data.Nurse

@Composable
fun SearchScreen(
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    // El texto buscado y el resultado los guarda el ViewModel, que pregunta al back-end
    val searchViewModel: SearchViewModel = viewModel()
    val searchUiState = searchViewModel.searchUiState
    var selected by remember { mutableStateOf("") }
    var clicks by remember { mutableStateOf(0) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(color = colorResource(id = R.color.background))
            .padding(20.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                painter = painterResource(id = R.drawable.ic_search),
                contentDescription = stringResource(id = R.string.common_icon_description),
                tint = colorResource(id = R.color.icon_tint),
                modifier = Modifier.size(36.dp)
            )
            Spacer(modifier = Modifier.width(10.dp))
            Text(
                text = stringResource(id = R.string.search_title),
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold,
                color = colorResource(id = R.color.text_primary)
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        TextField(
            value = searchViewModel.query,
            onValueChange = { searchViewModel.updateQuery(it) },
            label = { Text(text = stringResource(id = R.string.search_label)) },
            leadingIcon = {
                Icon(
                    painter = painterResource(id = R.drawable.ic_search),
                    contentDescription = stringResource(id = R.string.common_icon_description),
                    tint = colorResource(id = R.color.icon_tint)
                )
            },
            singleLine = true,
            keyboardOptions = KeyboardOptions.Default.copy(
                keyboardType = KeyboardType.Text,
                imeAction = ImeAction.Search
            ),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = {
                selected = ""
                searchViewModel.searchNurse()
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = colorResource(id = R.color.primary),
                contentColor = colorResource(id = R.color.text_on_primary)
            ),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = stringResource(id = R.string.search_btn))
        }

        Spacer(modifier = Modifier.height(16.dp))

        Column(modifier = Modifier.weight(1f)) {
            when (searchUiState) {
                is SearchUiState.Start -> {}

                is SearchUiState.Loading -> Text(
                    text = stringResource(id = R.string.search_loading),
                    fontSize = 16.sp,
                    color = colorResource(id = R.color.text_primary)
                )

                is SearchUiState.Error -> Text(
                    text = stringResource(id = R.string.search_error),
                    fontSize = 16.sp,
                    color = colorResource(id = R.color.text_primary)
                )

                is SearchUiState.NotFound -> {
                    Text(
                        text = stringResource(id = R.string.search_results_title, 0),
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = colorResource(id = R.color.text_primary)
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = stringResource(id = R.string.search_not_found),
                        fontSize = 16.sp,
                        color = colorResource(id = R.color.text_primary)
                    )
                }

                is SearchUiState.Success -> {
                    Text(
                        text = stringResource(id = R.string.search_results_title, 1),
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = colorResource(id = R.color.text_primary)
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    NurseResultCard(
                        nurse = searchUiState.nurse,
                        onSelect = { selected = searchUiState.nurse.full_name }
                    )
                }
            }
        }

        if (selected.isNotEmpty()) {
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = stringResource(id = R.string.search_selected, selected),
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = colorResource(id = R.color.success)
            )
        }

        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = stringResource(id = R.string.home_clicks, clicks),
            fontSize = 16.sp,
            color = colorResource(id = R.color.text_primary)
        )

        Spacer(modifier = Modifier.height(8.dp))
        Button(
            onClick = { clicks = clicks + 1 },
            colors = ButtonDefaults.buttonColors(
                containerColor = colorResource(id = R.color.primary_dark),
                contentColor = colorResource(id = R.color.text_on_primary)
            )
        ) {
            Text(text = stringResource(id = R.string.home_btn_click))
        }
        Spacer(modifier = Modifier.height(12.dp))
        Button(
            onClick = onBack,
            colors = ButtonDefaults.buttonColors(
                containerColor = colorResource(id = R.color.secondary),
                contentColor = colorResource(id = R.color.text_on_primary)
            ),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = stringResource(id = R.string.common_back_home))
        }

    }
}

@Composable
private fun NurseResultCard(
    nurse: Nurse,
    onSelect: () -> Unit
) {
    Card(
        colors = CardDefaults.cardColors(
            containerColor = colorResource(id = R.color.card_background)
        ),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_person),
                    contentDescription = stringResource(id = R.string.common_icon_description),
                    tint = colorResource(id = R.color.icon_tint),
                    modifier = Modifier.size(28.dp)
                )
                Spacer(modifier = Modifier.width(10.dp))
                Column {
                    Text(
                        text = stringResource(id = R.string.list_nurse_name, nurse.full_name),
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = colorResource(id = R.color.text_primary)
                    )
                    Text(
                        text = stringResource(id = R.string.search_nurse_user, nurse.user_name),
                        fontSize = 14.sp,
                        color = colorResource(id = R.color.text_secondary)
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick = onSelect,
                colors = ButtonDefaults.buttonColors(
                    containerColor = colorResource(id = R.color.primary),
                    contentColor = colorResource(id = R.color.text_on_primary)
                )
            ) {
                Text(text = stringResource(id = R.string.search_btn_select))
            }
        }
    }
}

@Preview(showBackground = true, name = "Search Preview")
@Composable
fun SearchScreenPreview() {
    SearchScreen(onBack = {})
}