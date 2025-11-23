package com.example.kmplistdemo.data

import com.example.kmplistdemo.domain.model.User
import kotlin.random.Random

fun getRandomUserList(): List<User> {
    // Create a sequence generator that will generate given sequence
    val generateRandomUser = generateSequence {
        val randomNo = Random.nextLong(10000001, 99999999)
        User(
            // userId 8 digit Int value
            userId = randomNo,

            userName = buildString {
                // generate 6 char user name.
                val userName = (1..4).map { ('a'..'z').random() }.joinToString("")
                append(userName)
                append(Random.nextInt(0, 99))
            },

            // profile image urls with id
            profileUrl = buildString {
                val profileId = randomNo.toString().substring(6)
                append("https://xsgames.co/randomusers/assets/avatars/female/${profileId.toInt()}.jpg")
            },

            fullName = buildString {
                // generate 20 char full name.
                val allowedChars = ('a'..'z')
                val firstNameFirstChar = ('A'..'Z').random()
                val lastNameFirstChar = ('A'..'Z').random()
                val firstName = (1..7).map { allowedChars.random() }.joinToString("")
                val lastName = (1..11).map { allowedChars.random() }.joinToString("")

                append(firstNameFirstChar).append(firstName)
                    .append(" ")
                    .append(lastNameFirstChar).append(lastName)
            },
            email = buildString {
                // generate 15 char random email .
                val allowedChars = ('a'..'z')
                append((1..10).map { allowedChars.random() }.joinToString(""))
                append("@gmail.com")
            },

            about = "Lorem Ipsum is simply dummy text of the printing and typesetting industry. Lorem Ipsum has been the industry's standard dummy text ever since the 1500s, when an unknown printer took a galley of type and scrambled it to make a type specimen book. It has survived not only five centuries, but also the leap into electronic typesetting, remaining essentially unchanged. It was popularised in the 1960s with the release of Letraset sheets containing Lorem Ipsum passages, and more recently with desktop publishing software like Aldus PageMaker including versions of Lorem Ipsum.\n" +
                    "\n" +
                    "Why do we use it?\n" +
                    "It is a long established fact that a reader will be distracted by the readable content of a page when looking at its layout. The point of using Lorem Ipsum is that it has a more-or-less normal distribution of letters, as opposed to using 'Content here, content here', making it look like readable English. Many desktop publishing packages and web page editors now use Lorem Ipsum as their default model text, and a search for 'lorem ipsum' will uncover many web sites still in their infancy. Various versions have evolved over the years, sometimes by accident, sometimes on purpose (injected humour and the like).\n" +
                    "\n" +
                    "\n" +
                    "Where does it come from?\n" +
                    "Contrary to popular belief, Lorem Ipsum is not simply random text. It has roots in a piece of classical Latin literature from 45 BC, making it over 2000 years old. Richard McClintock, a Latin professor at Hampden-Sydney College in Virginia, looked up one of the more obscure Latin words, consectetur, from a Lorem Ipsum passage, and going through the cites of the word in classical literature, discovered the undoubtable source. Lorem Ipsum comes from sections 1.10.32 and 1.10.33 of \"de Finibus Bonorum et Malorum\" (The Extremes of Good and Evil) by Cicero, written in 45 BC. This book is a treatise on the theory of ethics, very popular during the Renaissance. The first line of Lorem Ipsum, \"Lorem ipsum dolor sit amet..\", comes from a line in section 1.10.32"
        )
    }

    // generate 100 users & return list
    return generateRandomUser.take(20).toList()
}