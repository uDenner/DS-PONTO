import React from 'react';
import Header from './components/Header';
import Footer from './components/Footer';
import './App.css';

export default function App() {
  return (
    <div className="app-wrapper">
      <Header />
      
      <main className="content-container">
        {/* Principal (Hero) */}
        <section className="hero-section" id="home">
          <h2>OS IMBATÍVEIS</h2>
          <p className="slogan">Com Vitória Além da Morte!</p>
          <hr/>
        </section>

        {/* História */}
        <section className="info-section" id="historia">
          <h3>Nossa História</h3>
          <p>
            A Torcida Uniformizada Os Imbatíveis (TUI) é a principal e maior torcida organizada do Esporte Clube Vitória, fundada em 20 de outubro de 1997 em Salvador
            por um grupo de amigos apaixonados pelo clube. Desde então, a TUI tem sido uma presença constante e vibrante nas arquibancadas do Barradão, apoiando o Leão com fervor e dedicação.
            A TUI é conhecida por sua paixão inabalável, coreografias impressionantes e uma bateria que contagia a torcida. Com milhares de membros, a TUI é uma família unida pelo amor ao Vitória, sempre presente nos momentos de glória e desafios do clube.


          </p>
        </section>

        {/* NOVA SEÇÃO: Galeria de Fotos */}
        <section className="gallery-section">
          <h3>O Caldeirão do Barradão</h3>
          <div className="image-grid">
            <div className="image-card">
              <img src="src/assets/festa arquibancada.avif" alt="Mosaico TUI" />
              <p>Festa nas Arquibancadas</p>
            </div>
            <div className="image-card">
              <img src="src/assets/bateria os imbativeis.jpg" alt="Bateria da TUI" />
              <p>Bateria Ritmo Quente</p>
            </div>
            <div className="image-card">
              <img src="src/assets/padronização.jpg" alt="Padronização TUI" />
              <p>Invasão Rubro-Negra</p>
            </div>
          </div>
        </section>

        {/* Loja e Sócio */}
        <div className="cards-container">
          <section className="card-box" id="loja">
            <h3>Loja Oficial</h3>
            <p>Garanta os mantos oficiais, bonés, bermudas e acessórios oficiais da maior da Bahia.</p>
            <button className="btn-tui">Acessar Loja</button>
          </section>

          <section className="card-box" id="contato">
            <h3>Seja Sócio</h3>
            <p>Faça parte da história. Fortaleça a caminhada da TUI e garanta vantagens exclusivas.</p>
            <button className="btn-tui">Seja Sócio</button>
          </section>
        </div>
      </main>

      <Footer />
    </div>
  );
}