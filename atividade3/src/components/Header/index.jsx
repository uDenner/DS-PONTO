import React from 'react';
import './style.css';

export default function Header() {
    return (
    <header className="header-container">
        <div className="header-logo">
            <h1>OS IMBATÍVEIS</h1>
        </div>
        <nav className="header-nav">
            <ul>
                <li><a href="#home">Home</a></li>
                <li><a href="#historia">História</a></li>
                <li><a href="#loja">Loja</a></li>
                <li><a href="#contato">Seja Sócio</a></li>
            </ul>
        </nav>
    </header>
    );
}