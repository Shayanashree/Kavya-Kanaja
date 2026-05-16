import { useState, useEffect } from 'react';
import { motion, AnimatePresence } from 'motion/react';
import { Play, Pause, BookOpen, Quote, Info, X } from 'lucide-react';
import { Poem, WordMeaning } from '../data/poems';
import { getRecitationAudio } from '../services/geminiService';

interface PoemCardProps {
  poem: Poem;
}

export default function PoemCard({ poem }: PoemCardProps) {
  const [isPlaying, setIsPlaying] = useState(false);
  const [audioUrl, setAudioUrl] = useState<string | null>(null);
  const [selectedWord, setSelectedWord] = useState<WordMeaning | null>(null);
  const [showBhavartha, setShowBhavartha] = useState(false);
  const [isLoadingAudio, setIsLoadingAudio] = useState(false);

  const handlePlay = async () => {
    if (audioUrl) {
      const audio = document.getElementById('poem-audio') as HTMLAudioElement;
      if (isPlaying) {
        audio.pause();
      } else {
        audio.play();
      }
      setIsPlaying(!isPlaying);
    } else {
      setIsLoadingAudio(true);
      const url = await getRecitationAudio(poem.text);
      if (url) {
        setAudioUrl(url);
        setIsPlaying(true);
      }
      setIsLoadingAudio(false);
    }
  };

  const handleWordClick = (word: string) => {
    const meaning = poem.meanings.find(m => word.includes(m.word));
    if (meaning) {
      setSelectedWord(meaning);
    }
  };

  // Process text to make difficult words clickable
  const renderPoemText = () => {
    return poem.text.split('\n').map((line, i) => (
      <div key={i} className="mb-2">
        {line.split(' ').map((word, j) => {
          const isDifficult = poem.meanings.some(m => word.includes(m.word));
          return (
            <span
              key={j}
              onClick={() => isDifficult && handleWordClick(word)}
              className={`${isDifficult ? 'text-primary-700 underline decoration-dotted cursor-help hover:text-primary-900' : ''} mr-2 transition-colors`}
            >
              {word}
            </span>
          );
        })}
      </div>
    ));
  };

  return (
    <div className="w-full max-w-2xl mx-auto">
      <motion.div
        initial={{ opacity: 0, x: -20 }}
        animate={{ opacity: 1, x: 0 }}
        className="relative"
      >
        <div className="mb-6 flex items-center gap-3">
          <span className="px-3 py-1 bg-accent-amber text-accent-text text-[10px] font-bold rounded-full uppercase tracking-tighter">
            Poem of the Day
          </span>
          <span className="text-text-muted text-[10px] uppercase font-bold tracking-widest">Entry #402</span>
        </div>

        <div className="relative">
          <div className="absolute -left-8 top-0 text-7xl text-border-beige font-serif italic select-none">"</div>
          <h2 className="text-4xl md:text-5xl font-serif italic text-text-dark mb-8 leading-tight kannada-serif">
            {poem.title}
          </h2>
          
          <div className="space-y-6">
            <div className="text-xl md:text-2xl text-text-dark font-serif leading-relaxed kannada-serif">
              {renderPoemText()}
            </div>

            <AnimatePresence>
              {selectedWord && (
                <motion.div 
                  initial={{ opacity: 0, y: -10 }}
                  animate={{ opacity: 1, y: 0 }}
                  exit={{ opacity: 0, y: -10 }}
                  className="meaning-popover border-l-4 border-brand-primary"
                >
                  <div className="flex justify-between items-start mb-2">
                    <p className="text-sm font-bold text-brand-primary">Word Meaning: {selectedWord.word}</p>
                    <button onClick={() => setSelectedWord(null)} className="text-text-muted hover:text-text-dark">
                      <X size={16} />
                    </button>
                  </div>
                  <p className="text-sm text-text-dark leading-relaxed">
                    {selectedWord.meaning}
                  </p>
                </motion.div>
              )}
            </AnimatePresence>
          </div>
        </div>

        <div className="mt-12 flex flex-wrap gap-4">
          <button
            onClick={handlePlay}
            disabled={isLoadingAudio}
            className="px-8 py-3 bg-text-dark text-white rounded-full font-bold text-sm flex items-center gap-3 hover:bg-black transition-all active:scale-95 disabled:opacity-50"
          >
            {isLoadingAudio ? (
              <div className="w-4 h-4 border-2 border-white/20 border-t-white rounded-full animate-spin" />
            ) : isPlaying ? (
              <Pause size={18} fill="currentColor" />
            ) : (
              <Play size={18} fill="currentColor" />
            )}
            {isPlaying ? 'Pause' : 'Listen Recitation'}
          </button>
          
          <button 
            onClick={() => setShowBhavartha(!showBhavartha)}
            className="px-8 py-3 border-2 border-text-dark text-text-dark rounded-full font-bold text-sm hover:bg-surface-beige transition-all active:scale-95"
          >
            {showBhavartha ? 'Hide Analysis' : 'View Deep Analysis'}
          </button>
        </div>

        <AnimatePresence>
          {showBhavartha && (
            <motion.div
              initial={{ height: 0, opacity: 0 }}
              animate={{ height: 'auto', opacity: 1 }}
              exit={{ height: 0, opacity: 0 }}
              className="mt-8 p-6 bg-white border border-border-beige rounded-2xl"
            >
               <h3 className="text-[10px] font-bold text-text-muted uppercase tracking-widest mb-3">Interpretation</h3>
               <p className="text-text-dark font-serif leading-relaxed italic">
                 {poem.bhavartha}
               </p>
            </motion.div>
          )}
        </AnimatePresence>
      </motion.div>

      {audioUrl && (
        <audio
          id="poem-audio"
          src={audioUrl}
          onEnded={() => setIsPlaying(false)}
          className="hidden"
        />
      )}
    </div>
  );
}
