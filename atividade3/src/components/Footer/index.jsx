import React from 'react';
import './style.css';

export default function Footer() {
    return (
    <footer className="footer-container">
        <p>&copy; {new Date().getFullYear()} Torcida Os Imbatíveis - Comando Vermelho e Preto.</p>
        <p className="footer-sub">Desde 1997 apoiando o Esporte Clube Vitória.</p>
    </footer>
    );
}