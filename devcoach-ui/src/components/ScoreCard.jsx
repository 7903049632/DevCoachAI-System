export default function ScoreCard({ score }) {
  return (
    <div className="p-4 border border-green-700 bg-black text-green-300 rounded">

      <h2 className="text-lg mb-2">📊 Code Score</h2>

      {/* SCORE TEXT */}
      <div className="text-2xl mb-2">
        {score}/100
      </div>

      {/* PROGRESS BAR */}
      <div className="w-full bg-gray-800 h-3 rounded">
        <div
          className="h-3 bg-green-500 rounded"
          style={{ width: `${score}%` }}
        />
      </div>

    </div>
  );
}