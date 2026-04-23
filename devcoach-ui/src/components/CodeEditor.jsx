

export default function CodeEditor({ setCode }) {
  return (
    <div className="p-4">
      <textarea
        className="w-full h-64 bg-black border border-gray-700 p-3 text-green-300"
        placeholder="Paste your code here..."
        onChange={(e) => setCode(e.target.value)}
      />
    </div>
  );
}