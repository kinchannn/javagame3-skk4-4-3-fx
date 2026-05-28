/**
 * 洞窟００
 */
public class KSpriteGroupK00 extends KSpriteGroupJ00 implements KConstant {

	protected static final int		N0		= N00;
	protected static final int		K0		= K01_00;
	protected static final int		K1		= K01_01;
	protected static final int		K2		= K01_02;
	protected static final int		K3		= K01_03;
	protected static final int		K4		= K01_04;
	protected static final int		K5		= K01_05;
	protected static final int		K6		= K01_06;
	protected static final int		K7		= K01_07;
	protected static final int		K8		= K01_08;
	protected static final int		KA		= K01_10;
	protected static final int		KB		= K01_11;
	protected static final int		KC		= K01_12;
	protected static final int		KD		= K01_13;
	protected static final int		KE		= K01_14;
	protected static final int		KF		= K01_15;
	protected static final int		KG		= K01_16;

	protected static final int		H0		= K01_17;
	protected static final int		H1		= K01_18;
	protected static final int		H2		= K01_19;
	protected static final int		H3		= K01_20;
	protected static final int		H4		= K01_21;
	protected static final int		H5		= K01_22;
	protected static final int		H6		= K01_23;
	protected static final int		H7		= K01_24;
	protected static final int		H8		= K01_25;
	protected static final int		H9		= K01_26;
	protected static final int		J2		= J04_02;
	protected static final int		J3		= J04_03;

	protected static final int		CC		= K02_CC;
	protected static final int		UU		= K02_UU;
	protected static final int		DD		= K02_DD;
	protected static final int		LL		= K02_LL;
	protected static final int		RR		= K02_RR;
	protected static final int		UR		= K02_UR;
	protected static final int		DR		= K02_DR;
	protected static final int		DL		= K02_DL;
	protected static final int		UL		= K02_UL;

	protected static final int		B0		= K03_B0;
	protected static final int		B1		= K03_B1;
	protected static final int		B2		= K03_B2;
	protected static final int		B3		= K03_B3;
	protected static final int		B4		= K03_B4;
	protected static final int		B5		= K03_B5;
	protected static final int		B6		= K03_B6;
	protected static final int		B7		= K03_B7;
	protected static final int		B8		= K03_B8;
	protected static final int		B9		= K03_B9;
	protected static final int		BA		= K03_BA;
	protected static final int		BB		= K03_BB;
	protected static final int		BC		= K03_BC;
	protected static final int		BD		= K03_BD;

	protected static final int		G1		= G81;
	protected static final int		G2		= G82;
	protected static final int		G3_U	= G83_U;
	protected static final int		G3_D	= G83_D;
	protected static final int		G3_L	= G83_L;
	protected static final int		G3_R	= G83_R;
	protected static final int		G9		= G39;
	protected static final int		GA		= G61;

	protected static final int		T6		= T16;
	protected static final int		TA		= T56;

	/** Y移動量 */
	private		double				my		= 2;

	/**
	 * コンストラクタ
	 * @param panel パネル
	 */
	public KSpriteGroupK00(KPanel panel){

		super(panel);

	}

	/**
	 * コンストラクタ
	 * <pre>
	 * Y移動量を変更する際は当コンストラクタを使用してください。
	 * Y移動量のデフォルトは 2 です。
	 * </pre>
	 * @param panel パネル
	 * @param my 
	 */
	public KSpriteGroupK00(KPanel panel, double my){

		super(panel);

		// Y移動量を保持
		this.my = my;

	}

	/**
	 * スプライト配置
	 * @param js 地面データ
	 * return KSprite[] 生成したスプライト一覧
	 */
	public Object[] haitiSprite(int[] js){

		// スーパークラスを呼び出す
		Object[] spriteObjects = super.haitiSprite(js);

		// Y移動量がデフォルト値ではない場合、
		if(this.my != 2){

			// スプライト一覧の件数を取得
			int countSpriteObjects = spriteObjects.length;

			// スプライト一覧の件数分、ループ
			for(int i = 0; i < countSpriteObjects; i++){

				// スプライトを取得
				Object spriteObject = spriteObjects[i];

				// 地面スプライトの場合、
				if(spriteObject instanceof KSpriteJ00){

					// スプライトのY移動量を設定する
					((KSpriteJ00)spriteObject).setMY(this.my);

				// ドッグの場合、
				}else if(spriteObject instanceof KSpriteGroupT54){

					// スプライトのY移動量を設定する
					((KSpriteGroupT54)spriteObject).setMY(this.my);

				// 架線の場合、
				}else if(spriteObject instanceof KSpriteGroupT55){

					// スプライトのY移動量を設定する
					((KSpriteGroupT55)spriteObject).setMY(this.my);

				}

			} // end for スプライト一覧の件数分、ループ

		} // end if Y移動量がデフォルト値ではない場合

		// リターン
		return spriteObjects;

	} // end haitiSprite

}
