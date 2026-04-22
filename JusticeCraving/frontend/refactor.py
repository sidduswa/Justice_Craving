import os
import re

directories = [
    'src/app/pages',
]

def process_file(filepath):
    with open(filepath, 'r', encoding='utf-8') as f:
        content = f.read()

    # Skip files that already use templateUrl
    if 'templateUrl:' in content:
        return False

    # Regex to extract template (captures standard backtick strings)
    # Using a robust regex to handle backticks inside the template if they are escaped? 
    # But angular templates just use outer backticks. We match from `template: \`` up to `\`, styles` or `}`, etc.
    # Actually, simpler: since there are no other top-level keys before or after except styles/imports.
    template_match = re.search(r'template:\s*`([\s\S]*?)`\s*,?\s*(styles:|})', content)
    if not template_match:
        # Fallback if the previous regex didn't match something
        template_match = re.search(r'template:\s*`([\s\S]*?)`\s*,', content)
        if not template_match:
            print(f"Template not found in {filepath}")
            return False

    template_content = template_match.group(1).strip()
    
    # Check styles format
    styles_match = re.search(r'styles:\s*\[\s*`([\s\S]*?)`\s*\]', content)
    if not styles_match:
        styles_match = re.search(r'styles:\s*\[\s*\]', content)
        if styles_match:
            styles_content = ''
        else:
            styles_content = ''
    else:
        styles_content = styles_match.group(1).strip()

    base_path = filepath[:-3]
    html_path = base_path + '.html'
    scss_path = base_path + '.scss'

    # Write the html and scss files
    with open(html_path, 'w', encoding='utf-8') as f:
        f.write(template_content + '\n')
    
    with open(scss_path, 'w', encoding='utf-8') as f:
        f.write(styles_content if styles_content else '/* Specific styles go here */\n')
        
    # Replace the inline template and styles with url references
    filename = os.path.basename(base_path)
    # Create the replacement block
    replacement = f"templateUrl: './{filename}.html',\n    styleUrls: ['./{filename}.scss']"
    
    # We replace from template: to styles: [...] or styles: []
    # Regular expression to match both template and styles
    new_content = re.sub(r'template:\s*`[\s\S]*?`\s*,\s*styles:\s*(?:\[\s*`[\s\S]*?`\s*\]|\[\s*\])?\s*,?', replacement + ',', content)
    
    # Some standalone components might have styles as the last item without comma
    new_content = re.sub(r'template:\s*`[\s\S]*?`\s*,\s*styles:\s*(?:\[\s*`[\s\S]*?`\s*\]|\[\s*\])\s*}', replacement + '\n}', new_content)
    
    with open(filepath, 'w', encoding='utf-8') as f:
        f.write(new_content)
        
    print(f"Refactored {filename}.ts -> separated HTML and SCSS.")
    return True

for directory in directories:
    if os.path.exists(directory):
        for root, _, files in os.walk(directory):
            for file in files:
                if file.endswith('.component.ts'):
                    filepath = os.path.join(root, file)
                    process_file(filepath)
