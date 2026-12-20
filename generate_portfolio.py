from pathlib import Path
import markdown
import shutil

root = Path(__file__).resolve().parent
docs = root / "docs"
index = docs / "index.html"

readme = (root / "README.md").read_text(encoding="utf-8")

content = markdown.markdown(
    readme,
    extensions=["tables", "fenced_code", "toc"]
)

# Preserve the original Maven website
if index.exists():
    if "blackbattleship-portal" not in index.read_text(
        encoding="utf-8"
    ):
        shutil.copy2(index, docs / "maven.html")

html = """
<!DOCTYPE html>
<html lang="pt">
<head>
<meta charset="UTF-8">
<meta name="viewport"
      content="width=device-width, initial-scale=1.0">
<meta name="generator" content="blackbattleship-portal">
<title>BlackBattleship | Documentation</title>

<style>
* {
    box-sizing: border-box;
}

body {
    margin: 0;
    background: #0f172a;
    color: #e2e8f0;
    font-family: Arial, sans-serif;
    line-height: 1.7;
}

header {
    padding: 65px 20px;
    text-align: center;
    background: linear-gradient(120deg, #10243d, #17466c);
    border-bottom: 1px solid #334155;
}

header h1 {
    font-size: clamp(32px, 6vw, 56px);
    margin: 0;
    color: white;
}

header p {
    color: #cbd5e1;
}

nav {
    display: flex;
    flex-wrap: wrap;
    justify-content: center;
    gap: 12px;
    margin-top: 25px;
}

nav a {
    padding: 10px 20px;
    background: #1d4ed8;
    color: white;
    border-radius: 8px;
    text-decoration: none;
}

nav a:hover {
    background: #2563eb;
}

main {
    max-width: 1150px;
    margin: 35px auto;
    padding: 28px;
    background: #1e293b;
    border-radius: 12px;
    overflow-wrap: anywhere;
}

h1, h2, h3 {
    color: #93c5fd;
}

h2 {
    border-bottom: 1px solid #475569;
    padding-bottom: 12px;
}

a {
    color: #60a5fa;
}

table {
    display: block;
    overflow-x: auto;
    width: 100%;
    border-collapse: collapse;
}

th, td {
    border: 1px solid #475569;
    padding: 12px;
    text-align: left;
}

th {
    background: #172554;
}

tr:nth-child(even) {
    background: #243248;
}

pre {
    background: #0b1120;
    padding: 20px;
    border-radius: 8px;
    overflow-x: auto;
}

code {
    color: #93c5fd;
}

footer {
    text-align: center;
    padding: 30px;
    color: #94a3b8;
}

@media (max-width: 600px) {
    main {
        margin: 12px;
        padding: 16px;
    }
}
</style>
</head>

<body>
<header>
    <h1>BlackBattleship</h1>
    <p>Software Engineering · ISCTE-IUL</p>
    <p>Automated Software Testing & CI/CD</p>

    <nav>
        <a href="apidocs/index.html">Javadoc</a>
        <a href="maven.html">Maven Reports</a>
        <a href="https://github.com/LEI-129841/BlackBattleship">
            GitHub
        </a>
        <a href="https://youtu.be/feXkfqUh5TE">
            Demonstration
        </a>
    </nav>
</header>

<main>
""" + content + """
</main>

<footer>
    BlackBattleship — Software Engineering 2026/2027
</footer>
</body>
</html>
"""

docs.mkdir(exist_ok=True)
index.write_text(html, encoding="utf-8")

print("Documentation website generated successfully.")