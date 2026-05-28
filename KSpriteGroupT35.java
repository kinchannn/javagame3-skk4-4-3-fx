import java.util.List;

/**
 * 敵３５ フェニックス
 */
public class KSpriteGroupT35 extends KSpriteGroup implements KConstant {

	/** 攻撃パターン */
	public static final int			STARTING			= -1;
	public static final int			WAITING				= 0;
	public static final int			RETURN				= 1;
	public static final int			RUSH_1				= 2;
	public static final int			RUSH_2				= 3;
	public static final int			FIRE_1				= 4;
	public static final int			BEAM				= 5;
	public static final int			FIRE_2				= 6;
	public static final int			HAKAI_WAITING		= 100;
	public static final int			HAKAI				= 101;
	public static final int			HAKAI_ALL_1_WAITING	= 102;
	public static final int			HAKAI_ALL_1			= 103;
	public static final int			HAKAI_ALL_2_WAITING	= 104;
	public static final int			HAKAI_ALL_2			= 105;


	/** 機数 */
	private		int					REMAINING		= KSpriteT35.POS.length;

	/** 各機 */
	private		KSpriteT35[]		spriteT35s		= new KSpriteT35[REMAINING];

	/** キャンバス */
	private		KCanvasT35Pika		canvasT35Pika	= null;
	private		KCanvasT35Last		canvasT35Last	= null;

	/** 実行中 */
	private		int					countExec		= REMAINING;

	/** 時間待ち */
	private		int					waitTime		= 0;

	/** フェーズ */
	private		int					phase			= 0;

	/** 攻撃パターン */
	private		int					pattern			= STARTING;

	/** 被弾数 */
	private		int					hidan			= 0;

	/**
	 * コンストラクタ
	 * @param panel KPanel
	 */
	public KSpriteGroupT35(KPanel panel){

		super(panel);

		// ストーリーを停止する
		((KCtrlSKK)panel.getKCtrl()).getKStory().stop();

		// 機数分、ループ
		for(int i = 0; i < REMAINING; i++){

			// スプライトを生成
			spriteT35s[i] = new KSpriteT35(super.getKPanel(), i, this);

			// 攻撃パターンを指令
			spriteT35s[i].setPattern(STARTING);

			// スプライトを追加
			super.getKPanel().addSprite(LAYOUT_TEKI, spriteT35s[i]);

		}

		/** キャンバスを生成 */
		canvasT35Pika = new KCanvasT35Pika(super.getKPanel());

		// キャンバスを追加
		super.getKPanel().addCanvas(LAYOUT_STAR, canvasT35Pika);

		// ボス音スタート
		((KCtrlSKK)super.getKPanel().getKCtrl()).startMp3Boss(1);

		// 時間待ち
		waitTime = -1200;

	} // end KSpriteGroupT35

	/**
	 * 実行
	 * <pre>
	 * 当オブジェクトのふるまいを決定します。
	 * <pre>
	 */
	public void run(){

		// 時間待ち＋１
		waitTime++;

		// 出場中
		if(phase == 0){

			// 時間が来たら、
			if(waitTime == 0){

				// フェーズを戦闘中へ
				phase = 1;

				// 時間待ち
				waitTime = -180;

			}

		// 戦闘中
		}else if(phase == 1 || phase == 2){

			// 時間が来たら、
			if(waitTime == 0){

				// 実行中を初期化
				countExec = REMAINING;

				// 攻撃パターン決定
				if(pattern == RUSH_1 || pattern == RUSH_2){
					pattern = RETURN;
				}else{
					pattern = (int)(Math.random() * 4) + ((phase == 2)?1: 0) + RUSH_1;
				}

				// 攻撃パターン
				switch(pattern){

					// 所定の位置に戻る
					case RETURN:
					// 突撃１
					case RUSH_1:
					// 突撃２
					case RUSH_2:
					// 炎攻撃
					case FIRE_1:

						// 機数分、ループ
						for(int i = 0; i < REMAINING; i++){

							// スプライトを取得
							KSpriteT35 spriteT35 = spriteT35s[i];

							// 攻撃パターンを指令
							spriteT35.setPattern(pattern);

						} // end for 機数分、ループ

						// 突撃１の場合、
						if(pattern == RUSH_1){

							// フェニックス叫ぶ
							((KCtrlSKK)panel.getKCtrl()).shoutT35();

						// 突撃２の場合、
						}else if(pattern == RUSH_2){

							// フェニックス飛来
							((KCtrlSKK)panel.getKCtrl()).flyT35();

						// 炎攻撃の場合、
						}else if(pattern == FIRE_1){

							// レッドロック スプライトグループを生成
							KSpriteGroupX04 spriteGroupX04 = new KSpriteGroupX04(super.getKPanel());

							// レッドロック スプライトグループを追加
							super.getKPanel().addSpriteGroup(spriteGroupX04);

						} // end if

						// ブレイク
						break;

					// ビーム
					case BEAM:

						// フェニックスビーム
						((KCtrlSKK)panel.getKCtrl()).beamT35();

						// ブレイク
						break;

					// デフォルト
					default:

						// 何もしない

						// ブレイク
						break;

				} // end switch 攻撃パターン

			} // end if 時間が来たら

			// 炎攻撃の場合、
			if(pattern == FIRE_1){

				// 時間が来たら、
				if(waitTime == 1 || waitTime == 31 || waitTime == 61){

					// フェニックス炎
					((KCtrlSKK)panel.getKCtrl()).fireT35();


				}

			// ビームの場合、
			}else if(pattern == BEAM){

				// 時間が来たら、
				if(waitTime % 22 == 0){

					// ビーム
					KSpriteT9E spriteT9E = new KSpriteT9E(super.getKPanel());
					super.getKPanel().addSprite(LAYOUT_TEKI, spriteT9E);

					// 時間が来たら、
					if(waitTime >= 90){

						// パターン初期化
						pattern = WAITING;

						// 時間待ち
						waitTime = -60;

					}

				} // end if 時間が来たら

			// 火炎放射の場合、
			}else if(pattern == FIRE_2){

				// 3秒
				if(waitTime < 180){

					// 時間が来たら、
					if(waitTime % 3 == 0){

						// ビーム
						KSpriteT9F spriteT9F = new KSpriteT9F(super.getKPanel());
						super.getKPanel().addSprite(LAYOUT_TEKI, spriteT9F);

					}

				// 4秒
				}else if(waitTime < 240){

					// 何もしない

				// 4秒
				}else{

					// パターン初期化
					pattern = WAITING;

					// 時間待ち
					waitTime = -60;

				} // end if

			} // end if

		// 戦闘終了
		}else if(phase == 3){

			// 3秒
			if(waitTime < 180){

				// 何もしない

			// 3秒
			}else if(waitTime == 180){

				// 機数分、ループ
				for(int i = 0; i < REMAINING; i++){

					// スプライトを取得
					KSpriteT35 spriteT35 = spriteT35s[i];

					// 破壊を指令
					spriteT35.setPattern(HAKAI);

				} // end for 機数分、ループ

			// 6秒
			}else if(waitTime < 360){

				// 何もしない

			// 6秒
			}else if(waitTime == 360){

				// 機数分、ループ
				for(int i = 0; i < REMAINING; i++){

					// スプライトを取得
					KSpriteT35 spriteT35 = spriteT35s[i];

					// 一旦ストップを指令
					spriteT35.setPattern(HAKAI_ALL_1_WAITING);

				} // end for 機数分、ループ

			// 8秒
			}else if(waitTime < 480){

				// 何もしない

			// 8秒
			}else if(waitTime == 480){

				// 機数分、ループ
				for(int i = 0; i < REMAINING; i++){

					// スプライトを取得
					KSpriteT35 spriteT35 = spriteT35s[i];

					// 一気に破壊を指令
					spriteT35.setPattern(HAKAI_ALL_1);

				} // end for 機数分、ループ

				/** キャンバスを生成 */
				canvasT35Last = new KCanvasT35Last(super.getKPanel());

				// キャンバスを追加
				super.getKPanel().addCanvas(LAYOUT_KOKA, canvasT35Last);

			// 8.5秒
			}else if(waitTime < 510){

				// 何もしない

			// 8.5秒
			}else if(waitTime == 510){

				// フェニックス叫ぶ
				((KCtrlSKK)panel.getKCtrl()).shout02T35();

			// 15秒
			}else if(waitTime < 900){

				// 何もしない

			// 15秒
			}else if(waitTime == 900){

				// キャンバスを削除
				super.getKPanel().removeCanvas(LAYOUT_STAR, canvasT35Last);

				// ストーリーを再開する
				((KCtrlSKK)panel.getKCtrl()).getKStory().start();

				// スプライトグループを消す
				super.getKPanel().removeSpriteGroup(this);

			}

		} // end if

	} // end run

	/**
	 * 実行完了
	 */
	public void comp(){

		// 実行中−１
		countExec--;

		// 全て完了したら、
		if(countExec == 0){

			// 時間待ち
			waitTime = -30;

		}

	} // end comp

	/**
	 * 被弾
	 */
	public void hidan(){

		// 被弾数＋１
		hidan++;

		// 被弾数が1000未満の場合、
		if(hidan < 1000){

			// 耐える音
			((KCtrlSKK)panel.getKCtrl()).startWaveTekiTaeru();

			// リターン
			return;

		// 被弾数が1000の場合、
		}else if(hidan == 1000){

			// フェーズ変更
			phase = 2;

			// 機数分、ループ
			for(int i = 0; i < REMAINING; i++){

				// スプライトを取得
				KSpriteT35 spriteT35 = spriteT35s[i];

				// イメージを変更
				spriteT35s[i].setImage(1);

				// フェニックス叫ぶ
				((KCtrlSKK)panel.getKCtrl()).shoutT35();

			}

			// リターン
			return;

		// 被弾数が2000未満の場合、
		}else if(hidan < 2000){

			// 耐える音
			((KCtrlSKK)panel.getKCtrl()).startWaveTekiTaeru();

			// リターン
			return;

		// 被弾数が2000の場合、
		}else if(hidan == 2000){

			// フェーズを戦闘終了へ
			phase = 3;

			// パターン初期化
			pattern = HAKAI_WAITING;

			// 時間待ち
			waitTime = 0;

			// キャンバスを削除
			super.getKPanel().removeCanvas(LAYOUT_STAR, canvasT35Pika);

			// 機数分、ループ
			for(int i = 0; i < REMAINING; i++){

				// スプライトを取得
				KSpriteT35 spriteT35 = spriteT35s[i];

				// 攻撃パターンを指令
				spriteT35.setPattern(pattern);

			} // end for 機数分、ループ

			// 自機を取得
			KSpriteShip spriteShip = ((KCtrlSKK)panel.getKCtrl()).getSpriteShip();

			// ビームオートをやめる
			spriteShip.setAutoBeam(false);

			// フェニックス叫ぶ
			((KCtrlSKK)panel.getKCtrl()).shoutT35();

			// リターン
			return;

		} // end if

	} // end hidan

}
