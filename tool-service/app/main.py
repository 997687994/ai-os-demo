from flask import Flask, request, jsonify

app = Flask(__name__)

@app.route("/tools/web_scraper", methods=["POST"])
def web_scraper():
    data = request.get_json()
    url = data.get("url", "https://example.com")
    mode = data.get("mode", "fast")
    try:
        import requests
        from bs4 import BeautifulSoup
        response = requests.get(url, timeout=10)
        response.raise_for_status()
        soup = BeautifulSoup(response.text, 'html.parser')
        title = soup.title.string if soup.title else "No title"
        text_content = soup.get_text(separator='\n', strip=True)
        return jsonify({
            "success": True,
            "title": title,
            "url": url,
            "content_preview": text_content[:2000],
            "mode": mode
        })
    except Exception as e:
        return jsonify({
            "success": False,
            "error": str(e),
            "url": url
        })

@app.route("/tools/writing_ai", methods=["POST"])
def writing_ai():
    data = request.get_json()
    topic = data.get("topic", "Hello World")
    style = data.get("style", "professional")
    styles = {
        "professional": "professional and formal",
        "friendly": "friendly and conversational",
        "academic": "academic and scholarly"
    }
    style_desc = styles.get(style, "professional")
    
    text = f"""# {topic}

This is a {style_desc} piece about {topic}.

## Introduction
{topic} is an important subject that deserves attention. In this article, we will explore various aspects of {topic} and discuss its significance.

## Key Points
1. First, let's understand what {topic} means
2. Next, we'll examine why {topic} matters
3. Finally, we'll consider the future of {topic}

## Conclusion
In summary, {topic} is a fascinating topic with many implications. We hope this piece has provided valuable insights."""
    
    return jsonify({
        "success": True,
        "topic": topic,
        "style": style,
        "text": text
    })

@app.route("/tools/code_ai", methods=["POST"])
def code_ai():
    data = request.get_json()
    requirement = data.get("requirement", "Write a function")
    code_skeleton = f"""# Code Skeleton for: {requirement}

class Solution:
    def __init__(self):
        pass
    
    def execute(self):
        \"\"\"
        Main execution method
        \"\"\"
        # TODO: Implement logic based on requirement: {requirement}
        pass

def main():
    solution = Solution()
    solution.execute()

if __name__ == \"__main__\":
    main()
"""
    
    return jsonify({
        "success": True,
        "requirement": requirement,
        "code": code_skeleton,
        "language": "python"
    })

@app.route("/health", methods=["GET"])
def health():
    return jsonify({"status": "healthy"})

if __name__ == "__main__":
    app.run(host="0.0.0.0", port=8001, debug=True)
