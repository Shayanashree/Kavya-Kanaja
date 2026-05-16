package com.kavyakanaja.app.data

import com.kavyakanaja.app.models.Poem
import com.kavyakanaja.app.models.WordMeaning
import java.util.Calendar

object PoemProvider {
    val poems = listOf(
        Poem(
            id = "1",
            title = "ಬಾರಿಸು ಕನ್ನಡ ಡಿಂಡಿಮವ",
            author = "Kuvempu",
            text = "ಬಾರಿಸು ಕನ್ನಡ ಡಿಂಡಿಮವ\nಓ ಕರ್ನಾಟಕ ಹೃದಯ ಶಿವ\n\nಸತ್ತಂತಿಹರನು ಬಡಿದೆಬ್ಬಿಸು\nಕಚ್ಚಾಡುವರನು ಕೂಡಿಸು\nಹೊಟ್ಟೆಯ ಕಿಚ್ಚನು ಸವರಿಸು\nಒಟ್ಟಿಗೆ ಬಾಳುವ ಹಾದಿಯ ತೋರಿಸು",
            bhavartha = "This iconic poem by Kuvempu urges the people of Karnataka to awaken their cultural pride and unite.",
            meanings = listOf(
                WordMeaning("ಡಿಂಡಿಮವ", "A small drum (Dindima)"),
                WordMeaning("ಬಡಿದೆಬ್ಬಿಸು", "Wake up by striking/urging"),
                WordMeaning("ಕಿಚ್ಚನು", "Fire / Anger")
            ),
            poetBio = "Kuppali Venkatappa Puttappa (Kuvempu) was the first Kannada writer to receive the Jnanpith Award."
        ),
        Poem(
            id = "2",
            title = "ಬೆಳಗು",
            author = "D.R. Bendre",
            text = "ಮೂಡಲ ಮನೆಯ ಮುತ್ತಿನ ನೀರಿನ\nಎರಕವ ಹೊಯ್ದ\nನಿಲ್ಲದ ದೇವನ ಲೀಲೆಯ ನೋಡು\nನಿಲ್ಲದ ದೇವನ ಲೀಲೆಯ!",
            bhavartha = "Bendre describes the sunrise as 'pearl water' being poured onto the horizon.",
            meanings = listOf(
                WordMeaning("ಮೂಡಲ", "East"),
                WordMeaning("ಎರಕವ", "Pouring / Casting")
            ),
            poetBio = "D.R. Bendre was the second Kannada writer to receive the Jnanpith Award."
        )
    )

    fun getPoemOfTheDay(): Poem {
        val dayOfYear = Calendar.getInstance().get(Calendar.DAY_OF_YEAR)
        return poems[dayOfYear % poems.size]
    }
}
