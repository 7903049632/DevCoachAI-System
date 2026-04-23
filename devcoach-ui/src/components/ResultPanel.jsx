export default function ResultPanel({ result }) {
  if (!result) return null;

  let data = {};

  try {
    data = typeof result === "string" ? JSON.parse(result) : result;
  } catch {
    data = { message: result };
  }

  const getAIExplanation = () => {
    const diff = data.improvement ?? 0;

    if (diff > 20) {
      return "🚀 Major improvement detected. Code structure is much cleaner and optimized.";
    }

    if (diff > 0) {
      return "📈 Small improvement detected. Code quality improved slightly, but still has room for optimization.";
    }

    if (diff === 0) {
      return "⚖️ No significant change detected in code structure.";
    }

    return "⚠️ Code quality decreased due to higher complexity or inefficient patterns.";
  };

  return (
    <div className="p-4 border border-green-700 bg-black rounded text-green-300">

      {/* TITLE */}
      <h2 className="text-lg mb-3 text-green-400">
        📊 AI Analysis Report
      </h2>

      {/* STATUS */}
      <p className="text-white mb-3">
        {data.message}
      </p>

      {/* SCORE GRID */}
      <div className="grid grid-cols-3 gap-2 text-sm">

        <div className="p-2 border border-yellow-500 rounded">
          🟡 Old
          <div className="text-yellow-400 font-bold">
            {data.oldScore ?? "-"}
          </div>
        </div>

        <div className="p-2 border border-green-500 rounded">
          🟢 New
          <div className="text-green-400 font-bold">
            {data.newScore ?? "-"}
          </div>
        </div>

        <div className="p-2 border border-blue-500 rounded">
          ⚡ Change
          <div className="text-blue-400 font-bold">
            {data.improvement ?? "-"}
          </div>
        </div>

      </div>

      {/* SUGGESTIONS */}
      {data.suggestions?.length > 0 && (
        <div className="mt-3">
          <p className="text-purple-400 mb-1">💡 Suggestions</p>
          <ul className="list-disc ml-5 text-gray-300">
            {data.suggestions.map((s, i) => (
              <li key={i}>{s}</li>
            ))}
          </ul>
        </div>
      )}

      {/* 🧠 AI EXPLANATION (CLEAN VERSION - NO WARNINGS) */}
      <div className="mt-4 p-3 border border-purple-700 bg-black rounded">

        <h3 className="text-purple-400 mb-2">
          🧠 AI Explanation Engine
        </h3>

        <p className="text-gray-300">
          {getAIExplanation()}
        </p>

      </div>

    </div>
  );
}