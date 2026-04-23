# services/comparator.py

def compare_code(old_code: str, new_code: str):
    """
    Simple comparison logic:
    - Checks for nested loops reduction
    - Checks for fewer lines
    - Returns a score (0-100) and improvements/regressions
    """
    improvements = []
    regressions = []
    score = 50  # default

    # Simple checks
    if old_code.count("for ") > new_code.count("for "):
        improvements.append("Reduced nested loops")
        score += 20
    elif old_code.count("for ") < new_code.count("for "):
        regressions.append("Added more loops")
        score -= 20

    if len(new_code.splitlines()) < len(old_code.splitlines()):
        improvements.append("Code reduced in size")
        score += 10
    elif len(new_code.splitlines()) > len(old_code.splitlines()):
        regressions.append("Code increased in size")
        score -= 10

    # Clamp score 0-100
    score = max(0, min(100, score))

    return {
        "score": score,
        "improvements": improvements,
        "regressions": regressions
    }