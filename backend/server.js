import express from "express";
import cors from "cors";
import dotenv from "dotenv";
import { GoogleGenAI } from "@google/genai";

dotenv.config({
  path: "D:/AndroidStudioProjects/jetpack/AINoteSummarizerBackend/.env"
});
console.log("Gemini key loaded:", Boolean(process.env.GEMINI_API_KEY));


const app = express();
const port = process.env.PORT || 3000;

const ai = new GoogleGenAI({
  apiKey: process.env.GEMINI_API_KEY
});

app.use(cors());
app.use(express.json());

app.post("/summarize", async (req, res) => {
  try {
    const { text, mode } = req.body;
    console.log("Received mode:", mode);
    console.log("Received text:", text);


    if (!text || !mode) {
      return res.status(400).json({
        error: "Text and mode are required."
      });
    }

    const prompt = `${createInstruction(mode)}

Note:
${text}`;

    const response = await ai.models.generateContent({
      model: "gemini-2.5-flash-lite",
      contents: prompt
    });

    res.json({
      result: response.text
    });
  } catch (error) {
    console.error(error);
    res.status(500).json({
      error: "AI request failed."
    });
  }
});

function createInstruction(mode) {
  if (mode === "Summary") {
    return "Summarize this note in 2 to 4 clear sentences.";
  }

  if (mode === "Simplify") {
    return "Rewrite this note in simple beginner-friendly language.";
  }

  if (mode === "BulletPoints") {
    return "Convert this note into 4 to 7 clear bullet points.";
  }

  return "Summarize this note clearly.";
}

app.listen(port, () => {
  console.log(`Gemini backend running on port ${port}`);
});
