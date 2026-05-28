import java.util.*;

/**
 * あき２大陸４５
 */
public class KSpriteGroupJ45 extends KSpriteGroupJ00 implements KConstant {

	private	static final int[][]	JSS			= new int[][]{
		{ 0, N00, 1,N00, 2,N00, 3,N00, 4,N00, 5, J01, 6, J01, 7, J01, 8, J01, 9, J01, 10, J01, 11, J01, 12, J01, 13, J01, 14, J01, 15, J01, 16, J01, 17, J01, 18, J01, 0, J31, 1,J32, 2,J32, 3,J32,4,J33, 5, G61, 7, G61, 9, G61, 11, G61, 13, G61, 15, G61, 17, G31, 18, G31},
		{ 0, N00, 1,J01, 2,J01, 3,J01, 4,N00, 5, J01, 6, J01, 7, J01, 8, J01, 9, J01, 10, J01, 11, J01, 12, J01, 13, J01, 14, J01, 15, J01, 16, J01, 17, J01, 18, J01, 0, J34, 1,G32_2, 2,G32_3, 3,G32_1,4,J34, 17, G31, 18, G31},
		{ 0, N00, 1,J01, 2,J01, 3,J01, 4,N00, 5, N00, 6, N00, 7, N00, 8, N00, 9, N00, 10, N00, 11, N00, 12, N00, 13, N00, 14, N00, 15, N00, 16, N00, 17, N00, 18, J01, 0, J34, 1,G32_2, 2,G32_3, 3,G32_1,4,J36, 5, J32, 6, J32, 7, J32, 8, J32, 9, J32, 10, J32, 11, J32, 12, J32, 13, J32, 14, J32, 15, J32, 16, J32, 17, J33, 18, G31},
		{ 0, N00, 1,J01, 2,J01, 3,J01, 4,J01, 5, J01, 6, J01, 7, J01, 8, J01, 9, J01, 10, J01, 11, J01, 12, J01, 13, J01, 14, J01, 15, J01, 16, J01, 17, N00, 18, J01, 0, J34, 1,G41, 3,G41, 5, G72, 6, J41_0, 9, G72, 13, G72, 17, J34, 18, G31},
		{ 0, N00, 1,J01, 2,J01, 3,J01, 4,J01, 5, J01, 6, J01, 7, J01, 8, J01, 9, J01, 10, J01, 11, J01, 12, J01, 13, J01, 14, J01, 15, J01, 16, J01, 17, N00, 18, J01, 0, J34, 1,G41, 3,G41, 17, J34, 18, G31},
		{ 0, N00, 1,J01, 2,J01, 3,J01, 4,J01, 5, J01, 6, J01, 7, J01, 8, J01, 9, J01, 10, J01, 11, J01, 12, J01, 13, J01, 14, J01, 15, J01, 16, J01, 17, N00, 18, J01, 0, J34, 1,G41, 3,G41, 17, J34, 18, G31},
		{ 0, N00, 1,J01, 2,J01, 3,J01, 4,J01, 5, J01, 6, J01, 7, J01, 8, J01, 9, J01, 10, J01, 11, J01, 12, J01, 13, J01, 14, J01, 15, J01, 16, J01, 17, N00, 18, J01, 0, J34, 1,G31, 2,G31, 3,G31,4,G31, 17, J34, 18, G31},
		{ 0, N00, 1,J01, 2,J01, 3,J01, 4,J01, 5, J01, 6, J01, 7, J01, 8, J01, 9, J01, 10, J01, 11, J01, 12, J01, 13, J01, 14, J01, 15, J01, 16, J01, 17, N00, 18, J01, 0, J34, 1,G62, 3,G62, 5, G72, 6, J41_1, 9, G72, 13, G72, 17, J34, 18, G31},
		{ 0, N00, 1,J01, 2,J01, 3,J01, 4,J01, 5, J01, 6, J01, 7, J01, 8, J01, 9, J01, 10, J01, 11, J01, 12, J01, 13, J01, 14, J01, 15, J01, 16, J01, 17, N00, 18, J01, 0, J34, 16, G31, 17, J34, 18, G31},
		{ 0, N00, 1,J01, 2,J01, 3,J01, 4,J01, 5, J01, 6, J01, 7, J01, 8, J01, 9, J01, 10, J01, 11, J01, 12, J01, 13, J01, 14, J01, 15, J01, 16, J01, 17, N00, 18, J01, 0, J34, 1,G62, 3,G62, 16, G31, 17, J34, 18, G31},
		{ 0, N00, 1,J01, 2,J01, 3,J01, 4,J01, 5, J01, 6, J01, 7, J01, 8, J01, 9, J01, 10, J01, 11, J01, 12, J01, 13, J01, 14, J01, 15, J01, 16, J01, 17, N00, 18, J01, 0, J34, 16, G31, 17, J34, 18, G31},
		{ 0, N00, 1,J01, 2,J01, 3,J01, 4,J01, 5, N00, 6, N00, 7, N00, 8, N00, 9, J01, 10, J01, 11, N00, 12, N00, 13, N00, 14, N00, 15, N00, 16, J01, 17, N00, 18, J01, 0, J34, 1,G33, 2,G34, 3,G35,4,G33, 5, J31, 6, J32, 7, J32, 8, J33, 9, G62, 11, J31, 12, J32, 13, J32, 14, J32, 15, J33, 16, G31, 17, J34, 18, G31},
		{ 0, N00, 1,J01, 2,J01, 3,J01, 4,J01, 5, N00, 6, J01, 7, J01, 8, N00, 9, J01, 10, J01, 11, N00, 12, J01, 13, J01, 14, J01, 15, N00, 16, J01, 17, N00, 18, J01, 0, J34, 1,G41, 3,G41, 5, J34, 6, G41, 8, J34, 11, J34, 12, G31, 13, G41, 15, J34, 16, G31, 17, J34, 18, G31},
		{ 0, N00, 1,N00, 2,N00, 3,N00, 4,J01, 5, N00, 6, J01, 7, J01, 8, N00, 9, J01, 10, J01, 11, N00, 12, J01, 13, J01, 14, J01, 15, N00, 16, J01, 17, N00, 18, J01, 0, J36, 1,J32, 2,J32, 3,J33,4,G31, 5, J34, 6, G41, 8, J34, 9, G62, 11, J34, 12, G31, 13, G41, 15, J34, 16, G31, 17, J34, 18, G31},
		{ 0, J01, 1,J01, 2,J01, 3,N00, 4,J01, 5, N00, 6, J01, 7, J01, 8, N00, 9, J01, 10, J01, 11, N00, 12, J01, 13, J01, 14, J01, 15, N00, 16, J01, 17, N00, 18, J01, 0, G62, 2,G31, 3,J34,4,G31, 5, J34, 6, G41, 8, J34, 11, J34, 12, G31, 13, G41, 15, J34, 16, G31, 17, J34, 18, G31},
		{ 0, J01, 1,J01, 2,J01, 3,N00, 4,J01, 5, N00, 6, J01, 7, J01, 8, N00, 9, J01, 10, J01, 11, N00, 12, J01, 13, J01, 14, J01, 15, N00, 16, J01, 17, N00, 18, J01, 2, G31, 3,J34,4,G31, 5, J34, 6, G41, 8, J34, 9, G62, 11, J34, 12, G31, 13, G41, 15, J34, 16, G31, 17, J34, 18, G31},
		{ 0, J01, 1,J01, 2,J01, 3,N00, 4,J01, 5, N00, 6, J01, 7, J01, 8, N00, 9, J01, 10, J01, 11, N00, 12, J01, 13, J01, 14, J01, 15, N00, 16, J01, 17, N00, 18, J01, 0, G63, 2,G31, 3,J34,4,G31, 5, J34, 6, G41, 8, J34, 11, J34, 12, G31, 13, G41, 15, J34, 16, G31, 17, J34, 18, G31},
		{ 0, J01, 1,J01, 2,J01, 3,N00, 4,N00, 5, N00, 6, J01, 7, J01, 8, N00, 9, N00, 10, N00, 11, N00, 12, J01, 13, J01, 14, J01, 15, N00, 16, N00, 17, N00, 18, J01, 2, G31, 3,J36,4,J32, 5, J35, 6, G41, 8, J36, 9, J32, 10, J32, 11, J35, 12, G31, 13, G41, 15, J36, 16, J32, 17, J35, 18, G31},
	};

	// 表示した位置
	private		int								pos					= JSS.length;

	// ストップしたフラグ
	private		boolean							flgStop				= false;

	// フェーズ
	private		int								phase				= 0;

	// スプライトグループ一覧
	private		ArrayList<KSpriteGroupT43>		spriteGroupT43Lst	= new ArrayList<KSpriteGroupT43>();

	// スプライト地面一覧
	private		ArrayList<KSpriteJ00>			spriteJ00Lst		= new ArrayList<KSpriteJ00>();

	// スプライト位置情報一覧
	private		ArrayList<double[]>				movesLst			= new ArrayList<double[]>();

	/**
	 * コンストラクタ
	 */
	public KSpriteGroupJ45(KPanel panel, String storyParam){

		super(panel);

		if(storyParam != null){

			double x = Integer.parseInt(storyParam);

			super.getLayoutX(x);

		}

		// ループ
		for(int i = 0; i < 10; i++){

			// スプライトを生成
			KSpriteG38 sprite = new KSpriteG38(super.getKPanel(), i, this);

			// スプライトを追加
			super.getKPanel().addSprite(LAYOUT_JIMEN_1, sprite);

			// スプライトグループを設定
			sprite.setSpriteGroup(this);

			// スプライト追加（残機＋１）
			addSprite();

		} // end for ループ

		// ストーリーを停止する
		((KCtrlSKK)panel.getKCtrl()).getKStory().stop();

		// ステージ音ポーズ
		((KCtrlSKK)super.getKPanel().getKCtrl()).pauseMp3Stage();

		// ボス警告スタート
		((KCtrlSKK)super.getKPanel().getKCtrl()).startBossWarning();

	} // end KSpriteGroupJ45

	/**
	 * 実行メソッド
	 */
	public void run(){

		// 戦闘中の場合、
		if(phase == 0){

			// 一定時間経過の場合、
			if((time % 16) == 0){

				// ポジションを変更
				pos--;

				// 未配置データがある場合、
				if(pos >= 0){

					// 地面データを取得
					int[] js = JSS[pos];

					// スプライト配置
					super.haitiSprite(js);

				}

			} // end if 一定時間経過の場合

			// 全て配置した かつ ストップしていない場合、
			if(pos == -4 && !flgStop){

				// ストップしたフラグ
				flgStop = true;

				// 移動ストップ
				super.stopMove();

				// ボス音スタート
				((KCtrlSKK)super.getKPanel().getKCtrl()).startMp3Boss(0);

			}

			// 一定時間経過の場合、
			if(time % 1000 == 300){

				// スプライトを生成
				KSpriteGroupT43 spriteGroupT43 = new KSpriteGroupT43(super.getKPanel());

				// スプライトを追加
				super.getKPanel().addSpriteGroup(spriteGroupT43);

				// スプライトグループ一覧に追加
				spriteGroupT43Lst.add(spriteGroupT43);

			}

		// 地面爆発中の場合、
		}else if(phase == 1){

			// 0秒まで
			if(time < 0){

				// 何もしない

			// 3秒まで
			}else if(time < 180){

				// 時間が来たら
				if(time % 2 == 0){

					// スプライトを生成
					KSpriteT00 spriteT00 = new KSpriteT00(super.getKPanel());

					// 大きさを調整
					spriteT00.setFitWidth(64);
					spriteT00.setFitHeight(64);

					// 適当な場所へ配置
					spriteT00.setLayoutX(Math.random() * 600 - 32);
					spriteT00.setLayoutY(Math.random() * 600 - 32);

					// 爆発アニメーション時間間隔設定
					spriteT00.setTimeIntervalBomb(2);

					// スプライトを追加
					super.getKPanel().addSprite(LAYOUT_JIMEN_1, spriteT00);

					// いきなり爆発
					spriteT00.bomb();

				} // end if 時間が来たら

			// 5秒まで
			}else if(time < 300){

				// 何もしない

			// 5秒
			}else if(time == 300){

				// Yループ
				for(int y = -32; y < 600; y = y + 80){

					// Xループ
					for(int x = -48; x < 600; x = x + 80){

						// スプライトを生成
						KSpriteT00 spriteT00 = new KSpriteT00(super.getKPanel());

						// 大きさを調整
						spriteT00.setFitWidth(64);
						spriteT00.setFitHeight(64);

						// 配置
						spriteT00.setLayoutX(x);
						spriteT00.setLayoutY(y);

						// 爆発アニメーション時間間隔設定
						spriteT00.setTimeIntervalBomb(2);

						// スプライトを追加
						super.getKPanel().addSprite(LAYOUT_JIMEN_1, spriteT00);

						// いきなり爆発
						spriteT00.bomb();

					} // end for Xループ

				} // end for Yループ

			// 5.5秒
			}else if(time == 330){

				// スプライト地面一覧の件数を取得
				int countSpriteJ00Lst = spriteJ00Lst.size();

				// スプライト位置情報一覧生成
				movesLst = new ArrayList<double[]>(countSpriteJ00Lst);

				// スプライト地面一覧の件数分、ループ
				for(int i = 0; i < countSpriteJ00Lst; i++){

					// スプライト位置情報を生成
					double[] moves = new double[4];

					// moveX
					moves[0] = Math.random() * 6 + 1;
					moves[0] = (Math.random() < 0.5)?moves[0]: -moves[0];

					// moveY
					moves[1] = Math.random() * 6 + 1;
					moves[1] = (Math.random() < 0.5)?moves[1]: -moves[1];

					// 角度
					moves[2] = 0;

					// 角速度
					moves[3] = Math.random() * 10 - 5;

					// スプライト位置情報を設定
					movesLst.add(moves);

				} // end for スプライト地面一覧の件数分、ループ

				// 地面破壊中へ
				phase = 2;

			} // end if 3秒

		// 地面破壊中の場合、
		}else if(phase == 2){

			// 地面破壊中
			int countMoves = 0;

			// スプライト地面一覧の件数を取得
			int countSpriteJ00Lst = spriteJ00Lst.size();

			// スプライト地面一覧の件数分、ループ
			for(int i = 0; i < countSpriteJ00Lst; i++){

				// スプライト取得
				KSpriteJ00 spriteJ00 = spriteJ00Lst.get(i);

				// nullの場合、
				if(spriteJ00 == null){
					// コンティニュー
					continue;
				}

				// 地面破壊中＋１
				countMoves++;

				// スプライト位置情報を取得
				double[] moves = movesLst.get(i);

				// 位置を取得
				double x = spriteJ00.getLayoutX();
				double y = spriteJ00.getLayoutY();

				// X加算
				x = x + moves[0];

				// Y加算
				y = y + moves[1];

				// 画面の外に出た場合、
				if(x < -spriteJ00.getWidth() -100 || x > WIDTH + 100 || y < -spriteJ00.getHeight() -100 || y > HEIGHT + 100){

					// スプライト地面一覧から削除
					spriteJ00Lst.set(i, null);

					// スプライト位置情報一覧から削除
					movesLst.set(i, null);

					// スプライトを消す
					spriteJ00.removeSprite();

				} // end if 画面の外に出た場合

				// 位置を設定
				spriteJ00.setLayoutX(x);
				spriteJ00.setLayoutY(y);

				// 角度計算
				moves[2] = moves[2] + moves[3];

				// 角度設定
				spriteJ00.setRotate(moves[2]);

			} // end for スプライト地面一覧の件数分、ループ

			// 地面破壊中が無くなったら、
			if(countMoves == 0){

				// ボス音ストップ
				((KCtrlSKK)super.getKPanel().getKCtrl()).stopMp3Boss();

				// フェニックススプライトを生成
				KSpriteGroupT35 spriteGroupT35 = new KSpriteGroupT35(super.getKPanel());

				// フェニックススプライトを追加
				super.getKPanel().addSpriteGroup(spriteGroupT35);

				// スプライトグループを消す
				super.getKPanel().removeSpriteGroup(this);

				// 完了
				phase = 3;

			}

		} // else if 地面破壊後の場合、

	} // end run

	/**
	 * スプライト削除
	 * <pre>
	 * スプライトグループで管理しているスプライトを削除します。
	 * <pre>
	 * @return true − 削除後も他のスプライトは存在している ／ false − 存在していない
	 */
	public boolean removeSprite(){

		// スーパークラスを呼び出し。
		// スプライトが存在しているか返却してもらう
		boolean flgExist = super.removeSprite();

		// 地上の破壊できるスプライトが存在していない場合、
		if(!flgExist){

			// スプライトグループ一覧の件数を取得
			int countSpriteGroupT43Lst = spriteGroupT43Lst.size();

			// スプライトグループ一覧の件数分、ループ
			for(int i = 0; i < countSpriteGroupT43Lst; i++){

				// スプライトグループを取得
				KSpriteGroupT43 spriteGroupT43 = spriteGroupT43Lst.get(i);

				// 全ての残っている敵機を破壊する
				spriteGroupT43.allBomb();

			} // end for スプライトグループ一覧の件数分、ループ

			// 地面爆発中へ
			phase = 1;

			// 時間を戻す
			time = -120;

		} // end if スプライトが存在していない場合

		// リターン
		return flgExist;

	} // end removeSprite

	/**
	 * 破壊できないスプライトを追加
	 * <pre>
	 * 破壊できないスプライトを追加します。
	 * すべての破壊できるスプライトを破壊した後に、破壊できないスプライトを飛散させます。
	 * そのための仕組みです。
	 * スーパークラスから呼び出してもらっています。
	 * <pre>
	 * @param spriteJ00 破壊できないスプライト
	 */
	public void addSpriteJ00(KSpriteJ00 spriteJ00){

		spriteJ00Lst.add(spriteJ00);

	}

	/**
	 * 移動可能判定
	 * <pre>
	 * 移動可能であれば、trueを返します。
	 * オーバーライドします
	 * <pre>
	 * @return true−移動可能 ／ false−移動不可能
	 */
	public boolean isMove(){

		// 地面爆発中 または 地面破壊中の場合、
		if(phase == 1 || phase == 2){

			// 移動不可能
			return false;

		}

		// スーパークラスを呼び出す（スーパークラスで判定）
		return super.isMove();

	} // end isMove

}
