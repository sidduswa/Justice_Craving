const fs = require('fs');
const path = require('path');

const dirsToScan = [
    path.join(__dirname, 'src', 'app'),
    path.join(__dirname, 'src', 'app', 'pages'),
    path.join(__dirname, 'src', 'app', 'components', 'shared')
];

dirsToScan.forEach(dir => {
    if (!fs.existsSync(dir)) return;
    const files = fs.readdirSync(dir);
    
    files.forEach(file => {
        if (!file.endsWith('.ts') || !file.includes('.component.ts')) return;
        
        const filePath = path.join(dir, file);
        let content = fs.readFileSync(filePath, 'utf8');
        
        // Skip if already has templateUrl
        if (content.includes('templateUrl:')) return;
        
        // Extract template
        const templateRegex = /template:\s*`([\s\S]*?)`\s*,?/g;
        const templateMatch = templateRegex.exec(content);
        
        // Extract styles
        const stylesRegexArray = /styles:\s*\[([\s\S]*?)\]\s*,?/g;
        const stylesMatchArray = stylesRegexArray.exec(content);
        const stylesRegexString = /styles:\s*`([\s\S]*?)`\s*,?/g;
        const stylesMatchString = stylesRegexString.exec(content);
        
        if (!templateMatch) return;
        
        const template = templateMatch[1];
        let styles = '';
        if (stylesMatchArray && stylesMatchArray[1].trim()) {
            // It might be an array of backticks
            const innerMatch = /`([\s\S]*?)`/.exec(stylesMatchArray[1]);
            if (innerMatch) styles = innerMatch[1];
        } else if (stylesMatchString && stylesMatchString[1].trim()) {
            styles = stylesMatchString[1];
        }
        
        const baseName = file.replace('.ts', '');
        const htmlFile = path.join(dir, baseName + '.html');
        const scssFile = path.join(dir, baseName + '.scss');
        
        fs.writeFileSync(htmlFile, template);
        fs.writeFileSync(scssFile, styles || '/* Add styles here */');
        
        // Replace in component
        let newContent = content.replace(templateMatch[0], `templateUrl: './${baseName}.html',`);
        
        if (stylesMatchArray) {
            newContent = newContent.replace(stylesMatchArray[0], `styleUrls: ['./${baseName}.scss']`);
        } else if (stylesMatchString) {
            newContent = newContent.replace(stylesMatchString[0], `styleUrls: ['./${baseName}.scss']`);
        } else if (newContent.includes(`templateUrl: './${baseName}.html'`)) {
            newContent = newContent.replace(`templateUrl: './${baseName}.html',`, `templateUrl: './${baseName}.html',\n    styleUrls: ['./${baseName}.scss']`);
        }
        
        fs.writeFileSync(filePath, newContent);
        console.log('Refactored', file);
    });
});
