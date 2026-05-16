import { motion } from 'motion/react';
import { User, Award } from 'lucide-react';
import { Poem } from '../data/poems';

interface PoetCornerProps {
  poets: Poem[];
}

export default function PoetCorner({ poets }: PoetCornerProps) {
  // Get unique poets based on name
  const uniquePoets = Array.from(new Set(poets.map(p => p.author)))
    .map(name => poets.find(p => p.author === name)!);

  return (
    <div className="w-full max-w-5xl mx-auto px-4 py-8">
      <div className="flex items-center justify-between gap-3 mb-12 border-b border-border-beige pb-6">
        <div>
          <h2 className="font-display text-5xl text-text-dark">Poet's Corner</h2>
          <p className="text-text-muted text-sm uppercase tracking-widest mt-2 font-bold">Jnanpith Awardees & Literary Legends</p>
        </div>
        <Award className="text-brand-primary opacity-20" size={64} />
      </div>

      <div className="grid grid-cols-1 md:grid-cols-2 gap-8">
        {uniquePoets.map((poet, idx) => (
          <motion.div
            key={poet.author}
            initial={{ opacity: 0, y: 20 }}
            whileInView={{ opacity: 1, y: 0 }}
            viewport={{ once: true }}
            transition={{ delay: idx * 0.1 }}
            className="bg-white p-8 rounded-2xl shadow-sm border border-border-beige flex flex-col md:flex-row gap-8 hover:shadow-md transition-all group"
          >
            <div className="w-24 h-24 bg-surface-beige rounded-xl flex items-center justify-center flex-shrink-0 group-hover:bg-brand-primary/10 transition-colors">
              <User size={48} className="text-text-muted opacity-30 group-hover:text-brand-primary transition-colors" />
            </div>
            <div>
              <h3 className="font-display text-3xl text-text-dark mb-1">{poet.author}</h3>
              <p className="text-brand-primary text-xs font-bold uppercase tracking-widest mb-4">Legendary Poet</p>
              <p className="text-text-muted text-[15px] leading-relaxed font-serif italic border-l-2 border-border-beige pl-4">
                {poet.poetBio}
              </p>
            </div>
          </motion.div>
        ))}
      </div>
    </div>
  );
}
