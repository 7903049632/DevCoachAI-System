def analyze_code(code: str):

    issues = []
    suggestions = []

    loop_count = code.count("for") + code.count("while")
    nested_loop = code.count("for") > 1

    # ---------------------------
    # COMPLEXITY SCORE
    # ---------------------------
    complexity_score = 100

    complexity_score -= loop_count * 15

    if nested_loop:
        complexity_score -= 25
        issues.append("Nested loops detected")
        suggestions.append("Avoid nested loops using functions or maps")

    if "recursion" in code or code.count(code.split("(")[0]) > 2:
        complexity_score -= 20
        issues.append("Possible recursion detected")

    # ---------------------------
    # READABILITY SCORE
    # ---------------------------
    readability_score = 100

    if len(code) > 200:
        readability_score -= 20
        suggestions.append("Break long code into functions")

    if "_" not in code and code.islower():
        readability_score -= 10
        suggestions.append("Use better variable naming")

    # ---------------------------
    # OPTIMIZATION SCORE
    # ---------------------------
    optimization_score = 100

    if loop_count > 2:
        optimization_score -= 30
        suggestions.append("Too many loops detected")

    # ---------------------------
    # FINAL SCORE
    # ---------------------------
    final_score = int(
        (complexity_score + readability_score + optimization_score) / 3
    )

    # clamp values
    final_score = max(0, min(100, final_score))

    return {
        "complexityScore": max(0, complexity_score),
        "readabilityScore": max(0, readability_score),
        "optimizationScore": max(0, optimization_score),
        "finalScore": final_score,
        "issues": issues,
        "suggestions": suggestions,
        "recommendedTopics": ["Optimization", "Clean Code", "Loops"]
    }