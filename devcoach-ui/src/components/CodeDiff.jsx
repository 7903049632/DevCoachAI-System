export default function CodeDiff({ oldCode, newCode }) {
  return (
    <div className="grid grid-cols-2 gap-4 mt-4 text-sm">

      <div className="border border-red-700 p-3 bg-black rounded">
        <h3 className="text-red-400 mb-2">🟥 Old Code</h3>
        <pre className="text-gray-400 whitespace-pre-wrap">
          {oldCode}
        </pre>
      </div>

      <div className="border border-green-700 p-3 bg-black rounded">
        <h3 className="text-green-400 mb-2">🟩 New Code</h3>
        <pre className="text-green-300 whitespace-pre-wrap">
          {newCode}
        </pre>
      </div>

    </div>
  );
}