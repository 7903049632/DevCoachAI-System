from fastapi import FastAPI
from services.analyzer import analyze_code
from services.comparator import compare_code


app = FastAPI(title="DevCoach AI Service")

@app.get("/test")
def test():
    return {"message": "AI Service is working!"}

@app.post("/analyze-code")
def analyze_endpoint(code: dict):
    # expects {"code": "string"}
    result = analyze_code(code.get("code", ""))
    return result

@app.post("/compare-code")
def compare_endpoint(data: dict):
    old_code = data.get("oldCode", "")
    new_code = data.get("newCode", "")
    result = compare_code(old_code, new_code)
    return result