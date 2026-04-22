/** @type {import('tailwindcss').Config} */
module.exports = {
    content: [
        "./src/**/*.{html,ts}",
    ],
    darkMode: 'class',
    theme: {
        extend: {
            colors: {
                // Premium Dark Theme Colors
                'dark-bg': '#0A0A0A',
                'dark-surface': '#1A1A1A',
                'dark-card': '#2A2A2A',
                'gold': {
                    50: '#FFF9E5',
                    100: '#FFF3CC',
                    200: '#FFE799',
                    300: '#FFDA66',
                    400: '#FFCE33',
                    500: '#FFC200',
                    600: '#CC9B00',
                    700: '#997400',
                    800: '#664D00',
                    900: '#332600',
                },
                'deep-red': {
                    50: '#FEE2E2',
                    100: '#FEC5C5',
                    200: '#FD8B8B',
                    300: '#FC5151',
                    400: '#FB1717',
                    500: '#DC2626',
                    600: '#B91C1C',
                    700: '#991B1B',
                    800: '#7F1D1D',
                    900: '#671414',
                },
            },
            fontFamily: {
                'sans': ['Inter', 'sans-serif'],
                'heading': ['Outfit', 'sans-serif'],
            },
            backgroundImage: {
                'gradient-radial': 'radial-gradient(var(--tw-gradient-stops))',
                'gradient-conic': 'conic-gradient(from 180deg at 50% 50%, var(--tw-gradient-stops))',
                'gold-gradient': 'linear-gradient(135deg, #FFC200 0%, #CC9B00 100%)',
                'dark-gradient': 'linear-gradient(135deg, #0A0A0A 0%, #1A1A1A 100%)',
            },
            boxShadow: {
                'gold': '0 0 20px rgba(255, 194, 0, 0.3)',
                'red': '0 0 20px rgba(220, 38, 38, 0.3)',
                'glass': '0 8px 32px 0 rgba(31, 38, 135, 0.37)',
            },
            backdropBlur: {
                xs: '2px',
            },
            animation: {
                'fade-in': 'fadeIn 0.5s ease-in',
                'slide-in': 'slideIn 0.5s ease-out',
                'bounce-slow': 'bounce 2s infinite',
                'pulse-slow': 'pulse 3s infinite',
            },
            keyframes: {
                fadeIn: {
                    '0%': { opacity: '0' },
                    '100%': { opacity: '1' },
                },
                slideIn: {
                    '0%': { transform: 'translateY(-10px)', opacity: '0' },
                    '100%': { transform: 'translateY(0)', opacity: '1' },
                },
            },
        },
    },
    plugins: [],
}
