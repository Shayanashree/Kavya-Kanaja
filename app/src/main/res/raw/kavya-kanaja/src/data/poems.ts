export interface WordMeaning {
  word: string;
  meaning: string;
}

export interface Poem {
  id: string;
  title: string;
  author: string;
  text: string;
  bhavartha: string;
  meanings: WordMeaning[];
  poetBio: string;
  year?: string;
}

export const poems: Poem[] = [
  {
    id: "1",
    title: "ಬಾರಿಸು ಕನ್ನಡ ಡಿಂಡಿಮವ",
    author: "Kuvempu",
    text: "ಬಾರಿಸು ಕನ್ನಡ ಡಿಂಡಿಮವ\nಓ ಕರ್ನಾಟಕ ಹೃದಯ ಶಿವ\n\nಸತ್ತಂತಿಹರನು ಬಡಿದೆಬ್ಬಿಸು\nಕಚ್ಚಾಡುವರನು ಕೂಡಿಸು\nಹೊಟ್ಟೆಯ ಕಿಚ್ಚನು ಸವರಿಸು\nಒಟ್ಟಿಗೆ ಬಾಳುವ ಹಾದಿಯ ತೋರಿಸು",
    bhavartha: "This iconic poem by Kuvempu urges the people of Karnataka to awaken their cultural pride and unite. It calls for the 'Dindima' (drum) of Kannada to be played to rouse the sleeping spirit of the land.",
    meanings: [
      { word: "ಡಿಂಡಿಮವ", meaning: "A small drum (Dindima)" },
      { word: "ಬಡಿದೆಬ್ಬಿಸು", meaning: "Wake up by striking/urging" },
      { word: "ಕಿಚ್ಚನು", meaning: "Fire / Anger" }
    ],
    poetBio: "Kuppali Venkatappa Puttappa, popularly known by his pen name Kuvempu, was a Kannada poet, playwright, novelist and critic. He is the first Kannada writer to receive the Jnanpith Award."
  },
  {
    id: "2",
    title: "ಬೆಳಗು",
    author: "D.R. Bendre",
    text: "ಮೂಡಲ ಮನೆಯ ಮುತ್ತಿನ ನೀರಿನ\nಎರಕವ ಹೊಯ್ದ\nನಿಲ್ಲದ ದೇವನ ಲೀಲೆಯ ನೋಡು\nನಿಲ್ಲದ ದೇವನ ಲೀಲೆಯ!\n\nಕತ್ತಲೆಯ ಹರಿತ ಅರಿತವರ ಯಾರೋ\nಮತ್ತೆ ಬೆಳಗಿನ ಬಣ್ಣವ ತಂದವರೋ!",
    bhavartha: "Bendre describes the sunrise as 'pearl water' being poured onto the horizon. It's a mystical celebration of the eternal play of the divine in nature's daily rebirth.",
    meanings: [
      { word: "ಮೂಡಲ", meaning: "East" },
      { word: "ಎರಕವ", meaning: "Pouring / Casting" },
      { word: "ಲೀಲೆಯ", meaning: "Play / Divine sport" }
    ],
    poetBio: "Dattatreya Ramachandra Bendre was an eminent Kannada poet. He was the second Kannada writer to receive the Jnanpith Award."
  },
  {
    id: "3",
    title: "ಹಚ್ಚೇವು ಕನ್ನಡದ ದೀಪ",
    author: "D.S. Karki",
    text: "ಹಚ್ಚೇವು ಕನ್ನಡದ ದೀಪ\nಕರುನಾಡ ದೀಪ\nಸಿರಿಯಾದ ದೀಪ\n\nಹರಿಯುವ ಹಾಲಿನ ಹೊನಲಿನ ದೀಪ\nಮೆರೆಯುವ ಮುತ್ತಿನ ಸುರಿಮಳೆ ದೀಪ\nಕನ್ನಡದ ದೀಪ ಕರುನಾಡ ದೀಪ",
    bhavartha: "A song of hope and cultural lighting. It symbolizes the spreading of knowledge and cultural awareness across Karnataka like lighting a series of lamps.",
    meanings: [
      { word: "ಹೊನಲಿನ", meaning: "Flood / Stream" },
      { word: "ಸುರಿಮಳೆ", meaning: "Downpour of rain" }
    ],
    poetBio: "Durundheshwar Shanthayya Karki was a teacher and a famous Kannada poet known for his patriotic and simple lyrical poems."
  },
  {
    id: "4",
    title: "ಭಾವಗೀತೆ",
    author: "G.S. Shivarudrappa",
    text: "ಎದೆ ತುಂಬಿ ಹಾಡಿದೆನು ಅಂದು ನಾನು\nಮನ ತುಂಬಿ ನಕ್ಕಿದ್ದೆ ಮೆಲ್ಲ ನೀನು\n\nಹೇಳದೆಯೆ ಎಲ್ಲವನು ಮರೆತು ನಾನು\nಕೇಳದೆಯೆ ನನ್ನನ್ನೆ ಸೋತ ನೀನು",
    bhavartha: "A soft lyrical expression of love and silent understanding. It captures the essence of deep emotional connection without the need for many words.",
    meanings: [
      { word: "ಎದೆ ತುಂಬಿ", meaning: "Heartfully / With full chest" },
      { word: "ಸೋತ", meaning: "To lose / To be defeated by love" }
    ],
    poetBio: "G. S. Shivarudrappa was a Kannada poet, critic and academic who was the third writer from Kannada literature to be honored with the title of Rashtrakavi."
  },
  {
    id: "5",
    title: "ಸರ್ವಜ್ಞ ವಚನ (ಸೌಂದರ್ಯ)",
    author: "Sarvajna",
    text: "ಸಜ್ಜನರ ಸ್ನೇಹವದು ಮುಕ್ತಾಯ ಹಾರದಂತೆ\nಗೆಜ್ಜೆಗಳ ನಾದವದು ನಿರುತ ಕೇಳುವಂತೆ\nಹೆಜ್ಜೆಯೊಳು ಗುಜ್ಜ ಪಾದವನಿಟ್ಟಂತೆ\nಕಜ್ಜಾಯವನು ಸವಿದಂತೆ ಸರ್ವಜ್ಞ",
    bhavartha: "Sarvajna explains that friendship with good people is like a pearl necklace—it is beautiful, resonant like bells, and as sweet as a tasty dessert (Kajjaya).",
    meanings: [
      { word: "ಸಜ್ಜನರ", meaning: "Good / Noble people" },
      { word: "ಕಜ್ಜಾಯ", meaning: "A traditional sweet dish" },
      { word: "ಹಾರದಂತೆ", meaning: "Like a necklace" }
    ],
    poetBio: "Sarvajna was a Kannada poet, pragmatist and philosopher who was known for his three-line poems called Tripadis."
  }
];
