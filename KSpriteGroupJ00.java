import java.util.ArrayList;

/**
 * 地面共通
 */
public class KSpriteGroupJ00 extends KSpriteGroup implements KConstant {

	/** 移動ストップフラグ */
	private			boolean		flgStopMove		= false;

	/** 残機 */
	private			int			remaining		= 0;

	/** 座標X */
	private			double		x				= 0;

	/**
	 * コンストラクタ
	 */
	public KSpriteGroupJ00(KPanel panel){

		super(panel);

	}

	/**
	 * X位置設定
	 * <pre>
	 * 最初のX位置を変更したい場合は、このメソッドで定義してください。
	 * <pre>
	 * @param x X
	 */
	public void getLayoutX(double x){
		this.x = x;
	}

	/**
	 * 実行
	 * <pre>
	 * 当オブジェクトのふるまいを決定します。（通常は）
	 * 継承先で定義をしてください。
	 * <pre>
	 */
	public void run(){
	}

	/**
	 * スプライト配置
	 * @param js 地面データ
	 * return KSprite[] 生成したスプライト一覧
	 */
	public Object[] haitiSprite(int[] js){

		// 地面データ数を取得
		int countJs = js.length;

		// スプライトオブジェクト一覧
		ArrayList<Object> spriteObjectLst = new ArrayList<Object>();

		// 地面データ数分、ループ
		for(int i = 0; i < countJs; i = i + 2){

			// 位置取得
			int mx = js[i];

			// 地面種類取得
			int j = js[i + 1];

			// スプライト
			KSprite sprite = null;
			KSpriteGroup spriteGroup = null;

			// パラメータ
			String strStoryParam = null;

			// 種類により分岐
			switch(j){

				// なし
				case N00:

					// 何もしない

					// ブレイク
					break;

				// 地面 32ドット 破壊不可
				case J01:
				case J02:
				case J03:
				case J05:
				case J06:
				case J07:
				case J08:
				case J11:
				case J12:
				case J21:
				case J22:

					// スプライトを生成
					sprite = new KSpriteJ01(super.getKPanel(), x + mx * 32, j);

					// スプライトを追加
					super.getKPanel().addSprite(LAYOUT_JIMEN_0, sprite);

					// ブレイク
					break;

				// 地面 128ドット 破壊不可
				case J04_00:
				case J04_01:
				case J04_02:
				case J04_03:

					// スプライトを生成
					sprite = new KSpriteJ04(super.getKPanel(), x + mx * 32, j);

					// スプライトを追加
					super.getKPanel().addSprite(LAYOUT_JIMEN_0, sprite);

					// ブレイク
					break;

				// 地面 32ドット 破壊不可
				case J31:
				case J32:
				case J33:
				case J34:
				case J35:
				case J36:

					// スプライトを生成
					sprite = new KSpriteJ31(super.getKPanel(), x + mx * 32, j);

					// スプライトを追加
					super.getKPanel().addSprite(LAYOUT_JIMEN_0, sprite);

					// ブレイク
					break;

				// 地面 プリセット基盤 破壊不可
				case J41_0:
				case J41_1:

					// スプライトを生成
					sprite = new KSpriteJ41(super.getKPanel(), x + mx * 32, j);

					// スプライトを追加
					super.getKPanel().addSprite(LAYOUT_JIMEN_0, sprite);

					// ブレイク
					break;

				// 地面 ヒエログリフ 破壊不可
				case J42_0:
				case J42_1:

					// スプライトを生成
					sprite = new KSpriteJ42(super.getKPanel(), x + mx * 32, j);

					// スプライトを追加
					super.getKPanel().addSprite(LAYOUT_JIMEN_0, sprite);

					// ブレイク
					break;

				// 地面 32ドット 破壊可能 アニメ
				case G01:

					// スプライトを生成
					sprite = new KSpriteG01(super.getKPanel(), x + js[i] * 32);

					// スプライトを追加
					super.getKPanel().addSprite(LAYOUT_JIMEN_1, sprite);

					// ブレイク
					break;

				// 地面 64ドット 破壊可能
				case G11:
				case G12:

					// スプライトを生成
					sprite = new KSpriteG11(super.getKPanel(), x + js[i] * 32, j);

					// スプライトを追加
					super.getKPanel().addSprite(LAYOUT_JIMEN_1, sprite);

					// ブレイク
					break;

				// 地面 32ドット 破壊可能 CPU
				case G31:
				case G32_0:
				case G32_1:
				case G32_2:
				case G32_3:
				case G33:
				case G34:
				case G35:
				case G36:

					// スプライトを生成
					sprite = new KSpriteG31(super.getKPanel(), x + mx * 32, j);

					// スプライトを追加
					super.getKPanel().addSprite(LAYOUT_JIMEN_1, sprite);

					// ブレイク
					break;

				// 地面 32ドット バリケード
				case G39:

					// スプライトを生成
					sprite = new KSpriteG39(super.getKPanel(), x + mx * 32);

					// スプライトを追加
					super.getKPanel().addSprite(LAYOUT_JIMEN_2, sprite);

					// ブレイク
					break;

				// 地面 64×32ドット 破壊可能 CPU
				case G41:

					// スプライトを生成
					sprite = new KSpriteG41(super.getKPanel(), x + mx * 32);

					// スプライトを追加
					super.getKPanel().addSprite(LAYOUT_JIMEN_1, sprite);

					// ブレイク
					break;

				// 地面 32×64ドット 破壊可能 CPU
				case G51:
				case G52:

					// スプライトを生成
					sprite = new KSpriteG51(super.getKPanel(), x + mx * 32, j);

					// スプライトを追加
					super.getKPanel().addSprite(LAYOUT_JIMEN_1, sprite);

					// ブレイク
					break;

				// 地面 64ドット 破壊可能 アニメ
				case G61:

					// スプライトを生成
					sprite = new KSpriteG61(super.getKPanel(), x + mx * 32);

					// スプライトを追加
					super.getKPanel().addSprite(LAYOUT_JIMEN_1, sprite);

					// ブレイク
					break;

				// 地面 64ドット 破壊可能 CPU
				case G62:
				case G63:

					// スプライトを生成
					sprite = new KSpriteG62(super.getKPanel(), x + mx * 32, j);

					// スプライトを追加
					super.getKPanel().addSprite(LAYOUT_JIMEN_1, sprite);

					// ブレイク
					break;

				// 地面 64ドット 破壊可能 シャチホコ
				case G64:

					// スプライトを生成
					sprite = new KSpriteG64(super.getKPanel(), x + js[i] * 32);

					// スプライトを追加
					super.getKPanel().addSprite(LAYOUT_JIMEN_1, sprite);

					// ブレイク
					break;

				// 地面 128ドット 破壊可能 CPU
				case G71:
				case G72:

					// スプライトを生成
					sprite = new KSpriteG71(super.getKPanel(), x + mx * 32, j);

					// スプライトを追加
					super.getKPanel().addSprite(LAYOUT_JIMEN_1, sprite);

					// ブレイク
					break;

				// 洞窟 地面 破壊不可
				case K01_00:
				case K01_01:
				case K01_02:
				case K01_03:
				case K01_04:
				case K01_05:
				case K01_06:
				case K01_07:
				case K01_08:
				case K01_10:
				case K01_11:
				case K01_12:
				case K01_13:
				case K01_14:
				case K01_15:
				case K01_16:
				case K01_17:
				case K01_18:
				case K01_19:
				case K01_20:
				case K01_21:
				case K01_22:
				case K01_23:
				case K01_24:
				case K01_25:
				case K01_26:

					// スプライトを生成
					sprite = new KSpriteK01(super.getKPanel(), x + mx * 32, j);

					// スプライトを追加
					super.getKPanel().addSprite(LAYOUT_JIMEN_0, sprite);

					// ブレイク
					break;

				// 洞窟 壁 破壊不可
				case K02_CC:
				case K02_UU:
				case K02_DD:
				case K02_LL:
				case K02_RR:
				case K02_UR:
				case K02_DR:
				case K02_DL:
				case K02_UL:

					// スプライトを生成
					sprite = new KSpriteK02(super.getKPanel(), x + mx * 32, j);

					// スプライトを追加
					super.getKPanel().addSprite(LAYOUT_JIMEN_2, sprite);

					// ブレイク
					break;

				// 洞窟 ブロック 破壊不可
				case K03_B0:
				case K03_B1:
				case K03_B2:
				case K03_B3:
				case K03_B4:
				case K03_B5:
				case K03_B6:
				case K03_B7:
				case K03_B8:
				case K03_B9:
				case K03_BA:
				case K03_BB:
				case K03_BC:
				case K03_BD:

					// スプライトを生成
					sprite = new KSpriteK03(super.getKPanel(), x + mx * 32, j);

					// スプライトを追加
					super.getKPanel().addSprite(LAYOUT_JIMEN_2, sprite);

					// ブレイク
					break;

				// 洞窟 ゴールドビル 破壊可能
				case G81:
				case G82:

					// スプライトを生成
					sprite = new KSpriteG81(super.getKPanel(), x + mx * 32, j);

					// スプライトを追加
					super.getKPanel().addSprite(LAYOUT_JIMEN_1, sprite);

					// ブレイク
					break;

				// 洞窟 サンドマスター 破壊可能
				case G83_U:
				case G83_D:
				case G83_L:
				case G83_R:

					// サンドマスターを生成
					sprite = new KSpriteG83(super.getKPanel(), x + mx * 32, j);

					// サンドマスターを追加
					super.getKPanel().addSprite(LAYOUT_JIMEN_1, sprite);

					// 砲台を生成
					KSpriteG84 spriteG84 = new KSpriteG84(panel, (KSpriteG83)sprite);

					// 砲台を追加
					panel.addSprite(LAYOUT_JIMEN_1, spriteG84);

					// サンドマスターに砲台を設定
					((KSpriteG83)sprite).setSpriteG84(spriteG84);

					// ブレイク
					break;

				// スプライトグループ 洞窟１
				case GROUP_K01:

					// スプライトを生成
					KSpriteGroupK01 spriteGroupK01 = new KSpriteGroupK01(super.getKPanel());

					// スプライトを追加
					super.getKPanel().addSpriteGroup(spriteGroupK01);

					// ブレイク
					break;

				// スプライトグループ 洞窟２
				case GROUP_K02:

					// スプライトを生成
					KSpriteGroupK02 spriteGroupK02 = new KSpriteGroupK02(super.getKPanel());

					// スプライトを追加
					super.getKPanel().addSpriteGroup(spriteGroupK02);

					// ブレイク
					break;

				// スプライトグループ 洞窟３
				case GROUP_K03:

					// スプライトを生成
					KSpriteGroupK03 spriteGroupK03 = new KSpriteGroupK03(super.getKPanel());

					// スプライトを追加
					super.getKPanel().addSpriteGroup(spriteGroupK03);

					// ブレイク
					break;

				// スプライトグループ 洞窟４
				case GROUP_K04:

					// スプライトを生成
					KSpriteGroupK04 spriteGroupK04 = new KSpriteGroupK04(super.getKPanel());

					// スプライトを追加
					super.getKPanel().addSpriteGroup(spriteGroupK04);

					// ブレイク
					break;

				// スプライトグループ 洞窟５
				case GROUP_K05:

					// スプライトを生成
					KSpriteGroupK05 spriteGroupK05 = new KSpriteGroupK05(super.getKPanel());

					// スプライトを追加
					super.getKPanel().addSpriteGroup(spriteGroupK05);

					// ブレイク
					break;

				// スプライトグループ 洞窟６
				case GROUP_K06:

					// スプライトを生成
					KSpriteGroupK06 spriteGroupK06 = new KSpriteGroupK06(super.getKPanel());

					// スプライトを追加
					super.getKPanel().addSpriteGroup(spriteGroupK06);

					// ブレイク
					break;

				// スプライトグループ 洞窟７
				case GROUP_K07:

					// スプライトを生成
					KSpriteGroupK07 spriteGroupK07 = new KSpriteGroupK07(super.getKPanel());

					// スプライトを追加
					super.getKPanel().addSpriteGroup(spriteGroupK07);

					// ブレイク
					break;

				// スプライトグループ 洞窟８
				case GROUP_K08:

					// スプライトを生成
					KSpriteGroupK08 spriteGroupK08 = new KSpriteGroupK08(super.getKPanel());

					// スプライトを追加
					super.getKPanel().addSpriteGroup(spriteGroupK08);

					// ブレイク
					break;

				// スプライトグループ 洞窟９
				case GROUP_K09:

					// スプライトを生成
					KSpriteGroupK09 spriteGroupK09 = new KSpriteGroupK09(super.getKPanel());

					// スプライトを追加
					super.getKPanel().addSpriteGroup(spriteGroupK09);

					// ブレイク
					break;

				// スプライトグループ 洞窟１０
				case GROUP_K10:

					// スプライトを生成
					KSpriteGroupK10 spriteGroupK10 = new KSpriteGroupK10(super.getKPanel());

					// スプライトを追加
					super.getKPanel().addSpriteGroup(spriteGroupK10);

					// ブレイク
					break;

				// スプライトグループ 洞窟１１
				case GROUP_K11:

					// スプライトを生成
					KSpriteGroupK11 spriteGroupK11 = new KSpriteGroupK11(super.getKPanel());

					// スプライトを追加
					super.getKPanel().addSpriteGroup(spriteGroupK11);

					// ブレイク
					break;

				// スプライトグループ 洞窟１２
				case GROUP_K12:

					// スプライトを生成
					KSpriteGroupK12 spriteGroupK12 = new KSpriteGroupK12(super.getKPanel());

					// スプライトを追加
					super.getKPanel().addSpriteGroup(spriteGroupK12);

					// ブレイク
					break;

				// シンプルホワイト
				case T15:

					// スプライトを生成
					KSpriteGroupT15 spriteGroupT15 = new KSpriteGroupT15(super.getKPanel(), null);

					// スプライトを追加
					super.getKPanel().addSpriteGroup(spriteGroupT15);

					// ブレイク
					break;

				// DCファイター
				case T16:

					// スプライトを生成
					KSpriteT16 spriteT16 = new KSpriteT16(super.getKPanel(), x + mx * 32);

					// スプライトを追加
					super.getKPanel().addSprite(LAYOUT_TEKI, spriteT16);

					// ブレイク
					break;

				// ドッグ
				case T54_L0:
				case T54_L1:
				case T54_R0:
				case T54_R1:

					// パラメータをセット
					strStoryParam = null;
					strStoryParam = (j == T54_L0)?"L0": strStoryParam;
					strStoryParam = (j == T54_L1)?"L1": strStoryParam;
					strStoryParam = (j == T54_R0)?"R0": strStoryParam;
					strStoryParam = (j == T54_R1)?"R1": strStoryParam;

					// スプライトを生成
					spriteGroup = new KSpriteGroupT54(super.getKPanel(), strStoryParam);

					// スプライトを追加
					super.getKPanel().addSpriteGroup(spriteGroup);

					// ブレイク
					break;

				// 架線
				case T55_0:
				case T55_L:
				case T55_R:

					// パラメータをセット
					strStoryParam = null;
					strStoryParam = (j == T55_0)?"0": strStoryParam;
					strStoryParam = (j == T55_L)?"L": strStoryParam;
					strStoryParam = (j == T55_R)?"R": strStoryParam;

					// スプライトを生成
					spriteGroup = new KSpriteGroupT55(super.getKPanel(), strStoryParam);

					// スプライトを追加
					super.getKPanel().addSpriteGroup(spriteGroup);

					// ブレイク
					break;

				// スプライトグループ SKKエンタープライズ
				case T56:

					// スプライトを生成
					spriteGroup = new KSpriteGroupT56(super.getKPanel());

					// スプライトを追加
					super.getKPanel().addSpriteGroup(spriteGroup);

					// ブレイク
					break;

				default:

					// エラーをスロー
					throw new IllegalStateException("地面クラスから生成するスプライトクラスがありません。値＝" + j);

			} // end switch 種類により分岐

			// スプライトグループが J40 または J45 の場合、
			if(this instanceof KSpriteGroupJ40 || this instanceof KSpriteGroupJ45){

				// スプライトが存在する場合、
				if(sprite != null){

					// スプライトグループを設定
					((KSpriteJ00)sprite).setSpriteGroup(this);

					// スプライトがG系の場合、
					if(sprite instanceof KSpriteG00){

						// 残機＋１
						remaining++;

					} 

				} // end if スプライトが存在する場合

			} // end if スプライトグループが J40 または J45 の場合

			// スプライトグループが J45 の場合、
			if(this instanceof KSpriteGroupJ45){

				// スプライトが存在する場合、
				if(sprite != null){

					// スプライトが破壊できない地面系の場合、
					if(sprite instanceof KSpriteJ00 && !(sprite instanceof KSpriteG00)){

						// スプライト地面グループにスプライトを追加
						((KSpriteGroupJ45)this).addSpriteJ00((KSpriteJ00)sprite);

					} 

				} // end if スプライトが存在する場合

			} // end if スプライトグループが J40 または J45 の場合

			// スプライトが存在する場合、
			if(sprite != null){
				// スプライトオブジェクト一覧に追加
				spriteObjectLst.add(sprite);

			// スプライトグループが存在する場合、
			}else if(spriteGroup != null){

				// スプライトオブジェクト一覧に追加
				spriteObjectLst.add(spriteGroup);

			}

		} // end for 地面データ数分、ループ

		// スプライト一覧をリターン
		return spriteObjectLst.toArray(new Object[0]);

	} // end haitiSprite

	/**
	 * スプライト追加（残機＋１）
	 * <pre>
	 * 下記の場合（AND条件）、当メソッドを呼び出してください。
	 * ・スプライトグループとして移動をストップする場合
	 * ・スプライトをサブクラスで追加した場合
	 * <pre>
	 */
	protected void addSprite(){
		// 残機＋１
		remaining++;
	}

	/**
	 * 移動ストップ
	 * <pre>
	 * 移動を停止します。
	 * <pre>
	 */
	public void stopMove(){

		// 移動ストップ
		flgStopMove = true;

	} // stopMove

	/**
	 * 移動可能判定
	 * <pre>
	 * 移動可能であれば、trueを返します。
	 * <pre>
	 * @return true−移動可能 ／ false−移動不可能
	 */
	public boolean isMove(){

		// 移動ストップでない場合、
		if(!flgStopMove){
			// 移動可能。trueでリターン
			return true;
		}

		// 移動ストップ中
		// かつ 残機がある場合、
		if(remaining > 0){
			// 移動不可能。falseでリターン
			return false;

		// 残機がない場合、
		}else{
			// 移動可能。trueでリターン
			return true;
		}

	} // end isMove

	/**
	 * スプライト削除
	 * <pre>
	 * スプライトグループで管理しているスプライトを削除します。
	 * <pre>
	 * @return true − 削除後も他のスプライトは存在している ／ false − 存在していない
	 */
	public boolean removeSprite(){

		// 残機−１
		remaining--;

		// 残機が無くなった場合、
		if(remaining == 0){

			// falseでリターン
			return false;

		}

		// trueでリターン
		return true;

	} // end removeSprite

}
