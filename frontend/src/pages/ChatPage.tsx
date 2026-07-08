import { useState } from "react";
import { sendMessage } from "../services/api";

type Message = {
  role: "user" | "ai";
  text: string;
};

function ChatPage() {
  const [question, setQuestion] = useState("");
  const [messages, setMessages] = useState<Message[]>([]);
  const [loading, setLoading] = useState(false);

  const handleSend = async () => {
    if (!question.trim()) return;

    const userQuestion = question;

    setMessages((prev) => [
      ...prev,
      { role: "user", text: userQuestion },
    ]);

    setQuestion("");

    try {
      setLoading(true);

      const response = await sendMessage(userQuestion);

      setMessages((prev) => [
        ...prev,
        { role: "ai", text: response.data.answer },
      ]);
    } catch (error) {
      alert("Failed to get response");
      console.error(error);
    } finally {
      setLoading(false);
    }
  };

  return (
    <div style={{ padding: "30px" }}>
      <h1>ChatWithPDF</h1>

      <div
        style={{
          border: "1px solid gray",
          height: "400px",
          overflowY: "auto",
          padding: "10px",
          marginBottom: "20px",
        }}
      >
        {messages.map((message, index) => (
          <p key={index}>
            <strong>{message.role === "user" ? "You" : "AI"}:</strong>{" "}
            {message.text}
          </p>
        ))}
      </div>

      <input
        type="text"
        placeholder="Ask a question..."
        value={question}
        onChange={(e) => setQuestion(e.target.value)}
      />

      <button onClick={handleSend} disabled={loading}>
        {loading ? "Thinking..." : "Send"}
      </button>
    </div>
  );
}

export default ChatPage;