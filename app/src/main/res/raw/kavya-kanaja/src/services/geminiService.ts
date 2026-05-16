import { GoogleGenAI } from "@google/genai";

const ai = new GoogleGenAI({ apiKey: process.env.GEMINI_API_KEY });

export async function explainWord(word: string, context: string) {
  try {
    const response = await ai.models.generateContent({
      model: "gemini-3-flash-preview",
      contents: `Explain the Kannada word "${word}" in the context of the following poem: "${context}". Provide the meaning in simple English. Keep it brief.`,
    });
    return response.text;
  } catch (error) {
    console.error("Gemini Error:", error);
    return "Meaning unavailable.";
  }
}

export async function generateBhavartha(poemText: string) {
  try {
    const response = await ai.models.generateContent({
      model: "gemini-3-flash-preview",
      contents: `Provide a beautiful, philosophical explanation (Bhavartha) for this Kannada poem in English: "${poemText}". Focus on the deeper meaning and emotional resonance.`,
    });
    return response.text;
  } catch (error) {
    console.error("Gemini Error:", error);
    return "Explanation unavailable.";
  }
}

export async function getRecitationAudio(poemText: string, voiceName: string = "Kore") {
  try {
    const response = await ai.models.generateContent({
      model: "gemini-3.1-flash-tts-preview",
      contents: [{ parts: [{ text: `Recite this Kannada poem with deep emotion and resonance: ${poemText}` }] }],
      config: {
        responseModalities: ["AUDIO"],
        speechConfig: {
          voiceConfig: {
            prebuiltVoiceConfig: { voiceName },
          },
        },
      },
    });

    const base64Audio = response.candidates?.[0]?.content?.parts?.[0]?.inlineData?.data;
    if (base64Audio) {
      return `data:audio/wav;base64,${base64Audio}`;
    }
    return null;
  } catch (error) {
    console.error("TTS Error:", error);
    return null;
  }
}
