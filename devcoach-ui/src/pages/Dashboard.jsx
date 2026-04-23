import { useState } from "react";
import CodeEditor from "../components/CodeEditor";
import ResultPanel from "../components/ResultPanel";
import ScoreCard from "../components/ScoreCard";
import CodeDiff from "../components/CodeDiff";
import { Link } from "react-router-dom";

export default function Dashboard() {
  const [oldCode, setOldCode] = useState("");
  const [newCode, setNewCode] = useState("");
  const [result, setResult] = useState(null);
  const [score, setScore] = useState(0);
  const [loading, setLoading] = useState(false);

  const analyzeCode = async () => {
    
    // 🧠 SMART FIX: allow single or compare mode
    if (!oldCode.trim() && !newCode.trim()) {
      setResult({ message: "⚠️ Please enter some code first" });
      return;
    }

    try {
      setLoading(true);

      let finalOldCode = oldCode.trim();
      let finalNewCode = newCode.trim();

      // 🟢 SMART MODE FIX
      // If only one is provided → use same code for both
      if (!finalOldCode) finalOldCode = finalNewCode;
      if (!finalNewCode) finalNewCode = finalOldCode;

      const res = await fetch("http://localhost:8080/api/compare", {
        method: "POST",
        headers: {
          "Content-Type": "application/json",
        },
        body: JSON.stringify({
          oldCode: finalOldCode,
          newCode: finalNewCode,
        }),
      });

      const data = await res.json();

      setScore(data.newScore || 0);

      setResult({
        message: "Analysis Completed ✅",
        oldScore: data.oldScore,
        newScore: data.newScore,
        improvement: data.improvement,
        suggestions: data.improvements || [],
        raw: data,
      });

    } catch (err) {
      console.log(err);
      setScore(0);
      setResult({
        message: "❌ Backend not connected or server error",
      });
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="min-h-screen bg-[#0f0f0f] text-green-400 p-6 font-mono">

      {/* HEADER */}
      <div className="flex justify-between items-center mb-6">
        <h1 className="text-2xl text-green-300">
          ⚡ DevCoach AI – Code Analyzer
        </h1>

        <Link
          to="/history"
          className="text-blue-400 underline hover:text-blue-300"
        >
          📜 View History
        </Link>
      </div>

      <div className="grid grid-cols-1 md:grid-cols-2 gap-6">

        {/* LEFT PANEL */}
        <div className="space-y-4">

          {/* OLD CODE */}
          <div>
            <h3 className="text-red-400 mb-1">🟥 Old Code</h3>
            <CodeEditor setCode={setOldCode} />
          </div>

          {/* NEW CODE */}
          <div>
            <h3 className="text-green-400 mb-1">🟩 New Code</h3>
            <CodeEditor setCode={setNewCode} />
          </div>

          {/* BUTTON */}
          <button
            onClick={analyzeCode}
            disabled={loading}
            className={`px-4 py-2 rounded border border-green-500 transition ${
              loading
                ? "opacity-50 cursor-not-allowed"
                : "hover:bg-green-900"
            }`}
          >
            {loading ? "🤖 AI Analyzing..." : "Analyze Code"}
          </button>

          <p className="text-sm text-gray-400 mt-2">
            Compare or analyze single code automatically 🚀
          </p>

        </div>

        {/* RIGHT PANEL */}
        <div className="space-y-4">

          <ScoreCard score={score} />

          <ResultPanel result={result} />

          <CodeDiff oldCode={oldCode} newCode={newCode} />

        </div>

      </div>
    </div>
  );
}