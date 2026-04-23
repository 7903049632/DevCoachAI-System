import { useEffect, useState } from "react";

export default function History() {
  const [history, setHistory] = useState([]);
  const [loading, setLoading] = useState(true);

  const fetchHistory = async () => {
    try {
      setLoading(true);

      const res = await fetch("http://localhost:8080/api/history");
      const data = await res.json();

      setHistory(data);
    } catch (err) {
      console.log(err);
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    fetchHistory();
  }, []);

  return (
    <div className="min-h-screen bg-[#0f0f0f] text-green-400 p-6 font-mono">

      {/* HEADER */}
      <h1 className="text-2xl text-green-300 mb-6">
        📜 Code Analysis History
      </h1>

      {loading && (
        <p className="text-yellow-400 animate-pulse">
          Loading history...
        </p>
      )}

      {/* EMPTY STATE */}
      {!loading && history.length === 0 && (
        <p className="text-gray-400">
          No history found. Run analysis first 🚀
        </p>
      )}

      {/* CARDS */}
      <div className="grid gap-4">

        {history.map((item, index) => (
          <div
            key={index}
            className="border border-green-700 p-4 rounded bg-black"
          >

            <div className="flex justify-between">
              <p className="text-blue-400">
                📊 Score: {item.newScore}
              </p>

              <p className="text-gray-500 text-sm">
                {new Date(item.timestamp).toLocaleString()}
              </p>
            </div>

            <div className="mt-2 text-sm">
              <p>🟡 Old: {item.oldScore}</p>
              <p>🟢 New: {item.newScore}</p>
              <p className="text-yellow-400">
                ⚡ Improvement: {item.improvement}
              </p>
            </div>

          </div>
        ))}

      </div>
    </div>
  );
}