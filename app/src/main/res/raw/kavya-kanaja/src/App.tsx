import { useState, useMemo } from 'react';
import { motion } from 'motion/react';
import { Book, Users, Sparkles, Feather } from 'lucide-react';
import { poems } from './data/poems';
import PoemCard from './components/PoemCard';
import PoetCorner from './components/PoetCorner';

export default function App() {
  const [activeTab, setActiveTab] = useState<'daily' | 'poets'>('daily');

  const poemOfTheDay = useMemo(() => {
    const today = new Date();
    const dayOfYear = Math.floor((today.getTime() - new Date(today.getFullYear(), 0, 0).getTime()) / 86400000);
    return poems[dayOfYear % poems.length];
  }, []);

  const formattedDate = new Date().toLocaleDateString('en-US', { 
    month: 'long', 
    day: 'numeric', 
    year: 'numeric' 
  });

  return (
    <div className="flex flex-col min-h-screen bg-bg-base font-sans overflow-hidden">
      {/* Header */}
      <header className="h-24 md:h-20 border-b border-border-beige flex items-center justify-between px-6 md:px-10 bg-white sticky top-0 z-50">
        <div className="flex items-center gap-4">
          <div className="w-10 h-10 bg-brand-primary rounded-lg flex items-center justify-center text-white font-bold text-xl">K</div>
          <div>
            <h1 className="text-xl md:text-2xl font-bold tracking-tight text-text-dark">
              Kavya-Kanaja <span className="text-brand-primary font-normal italic ml-2 text-sm md:text-lg">ಕಾವ್ಯ ಕನಜ</span>
            </h1>
            <p className="text-[10px] text-text-muted uppercase tracking-widest font-semibold flex items-center gap-2">
              Poetry Granary <span className="hidden md:inline">• National Pride Edition</span>
            </p>
          </div>
        </div>
        
        <div className="flex items-center gap-4 md:gap-6">
          <div className="text-right hidden sm:block">
            <p className="text-sm font-bold text-text-dark">{formattedDate}</p>
            <p className="text-xs text-text-muted">Nalku-Sutina-Kavite</p>
          </div>
          <nav className="flex bg-surface-beige p-1 rounded-full border border-border-beige scale-90 md:scale-100">
            <button
              onClick={() => setActiveTab('daily')}
              className={`px-4 py-1.5 rounded-full text-xs font-bold transition-all ${
                activeTab === 'daily' ? 'bg-text-dark text-white' : 'text-text-muted hover:text-text-dark'
              }`}
            >
              Daily
            </button>
            <button
              onClick={() => setActiveTab('poets')}
              className={`px-4 py-1.5 rounded-full text-xs font-bold transition-all ${
                activeTab === 'poets' ? 'bg-text-dark text-white' : 'text-text-muted hover:text-text-dark'
              }`}
            >
              Poets
            </button>
          </nav>
        </div>
      </header>

      {/* Main Content Area */}
      <main className="flex-1 flex flex-col md:flex-row overflow-y-auto">
        {activeTab === 'daily' ? (
          <>
            {/* Main Poem Display */}
            <section className="w-full md:w-[60%] p-6 md:p-12 lg:p-16 flex flex-col justify-center">
              <PoemCard poem={poemOfTheDay} />
            </section>

            {/* Sidebar Context */}
            <aside className="w-full md:w-[40%] sidebar-container p-6 md:p-10 flex flex-col gap-8">
              <div className="bg-white p-6 rounded-2xl shadow-sm border border-border-beige">
                <h3 className="text-xs font-bold text-text-muted uppercase tracking-widest mb-4">Poet's Corner</h3>
                <div className="flex gap-4 items-start">
                  <div className="w-20 h-20 bg-surface-beige rounded-xl flex-shrink-0 flex items-center justify-center">
                     <Users size={32} className="text-text-muted opacity-40" />
                  </div>
                  <div>
                    <h4 className="text-lg font-bold text-text-dark">{poemOfTheDay.author}</h4>
                    <p className="text-xs text-brand-primary font-semibold mb-2">Heritage Author</p>
                    <p className="text-sm text-text-muted leading-snug italic font-serif">
                      "{poemOfTheDay.poetBio.split('.')[0]}."
                    </p>
                  </div>
                </div>
              </div>

              <div className="flex-1 flex flex-col">
                <h3 className="text-xs font-bold text-text-muted uppercase tracking-widest mb-4">Bhavartha (Philosophical Essence)</h3>
                <div className="flex-1 bg-white/50 border border-border-beige rounded-2xl p-6 relative min-h-[200px]">
                  <p className="text-[15px] leading-relaxed text-text-dark font-serif italic">
                    {poemOfTheDay.bhavartha}
                  </p>
                  <div className="absolute bottom-6 left-6 right-6 flex items-center justify-between text-[11px] font-bold text-text-muted">
                    <span>DIFFICULTY: NOVICE</span>
                    <span>LENGTH: {poemOfTheDay.text.split('\n').length} LINES</span>
                  </div>
                </div>
              </div>

              <div className="grid grid-cols-2 gap-4">
                <div className="bg-text-dark p-4 rounded-xl text-white">
                  <p className="text-[10px] uppercase opacity-60 mb-1">Current Streak</p>
                  <p className="text-2xl font-bold font-serif italic">12 Days</p>
                </div>
                <div className="bg-brand-primary p-4 rounded-xl text-white">
                  <p className="text-[10px] uppercase opacity-60 mb-1">Words Mastered</p>
                  <p className="text-2xl font-bold font-serif italic">84</p>
                </div>
              </div>
            </aside>
          </>
        ) : (
          <section className="w-full p-10">
            <PoetCorner poets={poems} />
          </section>
        )}
      </main>

      {/* Playback Control Footer */}
      <footer className="h-20 bg-text-dark flex items-center px-10 gap-8">
        <div className="flex gap-4">
           {/* Controls would go here if we had a persistent player, 
               keeping the UI aesthetic consistent with the theme */}
           <div className="text-white/40 text-xs font-mono flex items-center gap-2">
             <Sparkles size={14} className="text-brand-primary" />
             KAVYA KANAJA PLAYER
           </div>
        </div>
        <div className="flex-1 flex flex-col gap-1">
          <div className="flex justify-between text-[10px] text-white/40 font-mono">
            <span>01:14</span>
            <span>03:45</span>
          </div>
          <div className="h-1.5 w-full bg-white/10 rounded-full overflow-hidden">
            <div className="h-full bg-brand-primary w-[35%] transition-all duration-500"></div>
          </div>
        </div>
      </footer>
    </div>
  );
}
