package com.onbinary.finder.data.model

import com.google.firebase.firestore.DocumentId
import com.onbinary.finder.domain.model.Job

data class JobDto(
    @DocumentId
    val id: String = "",
    val title: String = "",
    val company: String = "",
    val location: String = "",
    val lastDate: String = "",
    val description: String = "",
    val applyLink: String = "",
    val postedDate: String = "",
    val category: String = ""
)

fun JobDto.toDomain(): Job {
    return Job(
        id = id,
        title = title,
        company = company,
        location = location,
        lastDate = lastDate,
        description = description,
        applyLink = applyLink,
        postedDate = postedDate,
        category = category
    )
}

fun Job.toDto(): JobDto {
    return JobDto(
        id = id,
        title = title,
        company = company,
        location = location,
        lastDate = lastDate,
        description = description,
        applyLink = applyLink,
        postedDate = postedDate,
        category = category
    )
}
