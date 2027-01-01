            }
        void onBotOut(LivingEntity b) { bots.remove(b); if (bots.isEmpty()) end(true); }

        void end(boolean t1Won) {
            cancel(); cleanup();
            Location npc = new Location(s1.getWorld(), pl.getConfig().getDouble("ncc.x"), pl.getConfig().getDouble("npc.y"), pl.getConfig().getDouble("npc.z"));
            for (Player p : allPlayers()) {
                if (!p.isOnline()) continue;
                p.getInventory().clear(); p.setHealth(20); p.teleport(npc);
                boolean won = (d1.contains(p) && t1Won) || (t2.contains(p) && !t1Won);
                int d = lvl > 0 ? (won ? pl.getBotsConfig().getInt("presets." + lvl + ".elo-win", lvl) : -pl.getBotsConfig().getInt("presets." + lvl + ".elo-lose", 0)) : 0;
                pl.addResult(p.getUniqueId�������(������������������͕��5��ͅ���54���͕ɥ���锡ݽ������ɕ���񉽱��BB{BGBWBSB@�𽉽�����1<耬������������耈�ɕ��񉽱��BB{B�BCB[BWBwBcBWB�𽉽�����1<耈�������������(�������������(�������������������͡5�э��ѡ�̤�(���������(��������ٽ�������������쁉��̹��������ѥ����ɕ��ٔ�쁉��̹����Ƞ���(��������1����A���������A����̠���1����A��������􁹕܁�Ʌ�1�������Ĥ쁄��������Ȥ�ɕ��ɸ����(�����}
