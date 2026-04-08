package com.onbinary.finder.presentation.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.onbinary.finder.domain.model.Job
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun JobCard(
    job: Job,
    onClick: () -> Unit
) {
    val isPostedToday = isToday(job.postedDate)
    val isLastDateToday = isToday(job.lastDate)

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        onClick = onClick,
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = job.title,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = job.company, fontSize = 14.sp)
            Text(text = job.location, fontSize = 14.sp, color = Color.Gray)
            Spacer(modifier = Modifier.height(8.dp))
            
            Row(verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
                Text(
                    text = "Last Date: ${job.lastDate}",
                    fontSize = 12.sp,
                    color = if (isLastDateToday) Color.Red else Color.Black,
                    fontWeight = if (isLastDateToday) FontWeight.Bold else FontWeight.Normal
                )
                if (isPostedToday) {
                    Spacer(modifier = Modifier.width(8.dp))
                    Surface(
                        color = Color.Green,
                        shape = MaterialTheme.shapes.small
                    ) {
                        Text(
                            text = "NEW",
                            modifier = Modifier.padding(horizontal = 4.dp, vertical = 2.dp),
                            fontSize = 10.sp,
                            color = Color.White
                        )
                    }
                }
            }
        }
    }
}

fun isToday(dateString: String): Boolean {
    return try {
        val sdf = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
        val date = sdf.parse(dateString)
        val today = Calendar.getInstance()
        val compareDate = Calendar.getInstance()
        if (date != null) {
            compareDate.time = date
            today.get(Calendar.YEAR) == compareDate.get(Calendar.YEAR) &&
                    today.get(Calendar.DAY_OF_YEAR) == compareDate.get(Calendar.DAY_OF_YEAR)
        } else false
    } catch (e: Exception) {
        false
    }
}
